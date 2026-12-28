package com.dyeluxe.badge.upload;

import com.dyeluxe.Dyeluxe;
import com.dyeluxe.badge.Badge;
import com.dyeluxe.web.DyeluxeServer;

import java.io.IOException;
import java.net.URI;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

public final class UploadedBadges {
	private static final int BIGGEST_TOTAL = 15 * 1024 * 1024;

	private UploadedBadges() {}

	public static Map<String, Badge> download(URI pictureList, Set<String> names, Duration longestWait)
			throws IOException, InterruptedException {
		Map<String, UploadedPicture> listed = PictureListReader.read(DyeluxeServer.get(pictureList, longestWait));
		PictureFiles.keepOnly(listed.values().stream().map(UploadedPicture::fileName).collect(Collectors.toSet()));
		Map<String, Badge> badges = new HashMap<>();
		int total = 0;
		for (String name : new TreeSet<>(names)) {
			UploadedPicture picture = listed.get(name);
			if (picture == null) continue;
			try {
				total += downloadIfMissing(picture, pictureList, longestWait);
			} catch (IOException error) {
				if (!DyeluxeServer.connected()) throw error;
				Dyeluxe.LOGGER.warn("[Dyeluxe] Skipping the badge {}: {}", name, error.getMessage());
				continue;
			}
			if (total > BIGGEST_TOTAL) break;
			badges.put(name, new UploadedBadge(picture));
		}
		return Map.copyOf(badges);
	}

	private static int downloadIfMissing(UploadedPicture picture, URI pictureList, Duration longestWait)
			throws IOException, InterruptedException {
		try {
			return PictureFiles.read(picture).length;
		} catch (IOException notSavedYet) {
			byte[] png = DyeluxeServer.getBytes(pictureList.resolve("pictures/" + picture.fileName()), longestWait);
			PictureFiles.save(picture, png);
			return png.length;
		}
	}
}
