package com.dyeluxe.web;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class DyeluxeServer {
	public static final URI BADGES = URI.create("https://builds.laceholic.com/v2/badges");
	public static final Duration LONGEST_WAIT = Duration.ofSeconds(20);
	public static final Duration RECONNECT_WAIT = Duration.ofMinutes(1);

	private static final String SENDER = "Dyeluxe";
	private static final int BIGGEST_ANSWER = 1024 * 1024;
	private static final int HTTP_OK = 200;
	private static final Duration CONNECT_WAIT = Duration.ofSeconds(10);
	private static final HttpClient HTTP = HttpClient.newBuilder()
			.connectTimeout(CONNECT_WAIT)
			.followRedirects(HttpClient.Redirect.NEVER)
			.build();

	private static volatile boolean connected;

	private DyeluxeServer() {}

	public static boolean connected() {
		return connected;
	}

	public static void setConnected(boolean on) {
		connected = on;
	}

	public static String get(URI address, Duration longestWait) throws IOException, InterruptedException {
		return ask(address, HttpResponse.BodyHandlers.ofString(), longestWait);
	}

	public static byte[] getBytes(URI address, Duration longestWait) throws IOException, InterruptedException {
		return ask(address, HttpResponse.BodyHandlers.ofByteArray(), longestWait);
	}

	private static <Body> Body ask(URI address, HttpResponse.BodyHandler<Body> reader, Duration longestWait)
			throws IOException, InterruptedException {
		if (!connected) throw new IOException("the Dyeluxe server is turned off");
		HttpRequest request = HttpRequest.newBuilder(address).header("User-Agent", SENDER).GET().build();
		HttpResponse.BodyHandler<Body> limited = HttpResponse.BodyHandlers.limiting(reader, BIGGEST_ANSWER);
		HttpResponse<Body> response = waitFor(HTTP.sendAsync(request, limited), longestWait);
		if (response.statusCode() != HTTP_OK) throw new IOException("server answered HTTP " + response.statusCode());
		return response.body();
	}

	private static <Answer> Answer waitFor(CompletableFuture<Answer> answer, Duration longestWait)
			throws IOException, InterruptedException {
		try {
			return answer.get(longestWait.toMillis(), TimeUnit.MILLISECONDS);
		} catch (TimeoutException error) {
			throw new IOException("server took too long", error);
		} catch (ExecutionException error) {
			throw new IOException("server could not be reached", error.getCause());
		} finally {
			answer.cancel(true);
		}
	}
}
