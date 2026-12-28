package com.dyeluxe.screenshot;

//? if >=26.3 {
import com.dyeluxe.Dyeluxe;
import org.lwjgl.sdl.SDLClipboard;
import org.lwjgl.sdl.SDLError;
import org.lwjgl.sdl.SDL_ClipboardCleanupCallback;
import org.lwjgl.sdl.SDL_ClipboardDataCallback;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

final class ImageClipboard {
	private static final Map<Long, ByteBuffer> HELD = new ConcurrentHashMap<>();
	private static SDL_ClipboardDataCallback give;
	private static SDL_ClipboardCleanupCallback drop;

	private ImageClipboard() {}

	static void set(String type, byte[] bytes) {
		if (give == null) createCallbacks();
		ByteBuffer data = MemoryUtil.memAlloc(bytes.length);
		data.put(0, bytes);
		long address = MemoryUtil.memAddress0(data);
		HELD.put(address, data);
		try (MemoryStack stack = MemoryStack.stackPush()) {
			boolean copied = SDLClipboard.SDL_SetClipboardData(give, drop, address, stack.pointers(stack.ASCII(type)));
			if (!copied) Dyeluxe.LOGGER.warn("[Dyeluxe] Could not copy the screenshot: {}", SDLError.SDL_GetError());
		}
	}

	private static void createCallbacks() {
		give = SDL_ClipboardDataCallback.create((address, type, size) -> {
			ByteBuffer data = HELD.get(address);
			MemoryUtil.memPutAddress(size, data == null ? 0 : data.capacity());
			return data == null ? 0 : address;
		});
		drop = SDL_ClipboardCleanupCallback.create(address -> {
			ByteBuffer data = HELD.remove(address);
			if (data != null) MemoryUtil.memFree(data);
		});
	}
}
//?} else {
/*import com.dyeluxe.Dyeluxe;
import net.minecraft.util.Util;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;

// 26.2 runs on GLFW, which can only copy text, so the system's own tool copies the picture.
final class ImageClipboard {
	private static final int LONGEST_SECONDS = 10;
	private static final String FILE = "DYELUXE_SCREENSHOT";
	private static final String WINDOWS_SCRIPT = "Add-Type -AssemblyName System.Windows.Forms, System.Drawing; "
			+ "$picture = [System.Drawing.Image]::FromFile($env:" + FILE + "); "
			+ "[System.Windows.Forms.Clipboard]::SetImage($picture)";
	private static final String MAC_SCRIPT = "set the clipboard to (read (POSIX file (system attribute \"" + FILE + "\")) as «class PNGf»)";

	private ImageClipboard() {}

	// Returns what went wrong, or null if the picture was copied.
	static String set(File png) throws InterruptedException {
		List<String> command = command();
		String tool = command.getFirst();
		ProcessBuilder builder = new ProcessBuilder(command);
		builder.environment().put(FILE, png.getPath());
		builder.redirectInput(png);
		builder.redirectOutput(ProcessBuilder.Redirect.DISCARD);
		builder.redirectError(ProcessBuilder.Redirect.DISCARD);
		Process process;
		try {
			process = builder.start();
		} catch (IOException error) {
			Dyeluxe.LOGGER.warn("[Dyeluxe] Could not start {}", tool, error);
			return "could not start " + tool + ", is it installed?";
		}
		if (!process.waitFor(LONGEST_SECONDS, TimeUnit.SECONDS)) {
			process.destroy();
			return tool + " took too long";
		}
		return process.exitValue() == 0 ? null : tool + " failed with exit code " + process.exitValue();
	}

	private static List<String> command() {
		return switch (Util.getPlatform()) {
			case WINDOWS -> List.of("powershell.exe", "-NoProfile", "-NonInteractive", "-STA", "-Command", WINDOWS_SCRIPT);
			case OSX -> List.of("osascript", "-e", MAC_SCRIPT);
			default -> System.getenv("WAYLAND_DISPLAY") != null
					? List.of("wl-copy", "--type", "image/png")
					: List.of("xclip", "-selection", "clipboard", "-t", "image/png");
		};
	}
}
*///?}
