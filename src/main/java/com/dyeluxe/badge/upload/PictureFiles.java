package com.dyeluxe.badge.upload;

import com.dyeluxe.Dyeluxe;
import com.dyeluxe.config.SafeFile;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;

final class PictureFiles {
	static final String ENDING = ".png";
	static final int BIGGEST_FILE = 1024 * 1024;

	private PictureFiles() {}

	private static Path folder() {
		return SafeFile.config("badges");
	}

	static byte[] read(UploadedPicture picture) throws IOException {
		Path file = folder().resolve(picture.fileName());
		if (Files.size(file) > BIGGEST_FILE) throw new IOException("saved picture is too big");
		byte[] png = Files.readAllBytes(file);
		PictureCheck.check(png, picture);
		return png;
	}

	static void save(UploadedPicture picture, byte[] png) throws IOException {
		PictureCheck.check(png, picture);
		SafeFile.write(folder().resolve(picture.fileName()), png);
	}

	static void keepOnly(Set<String> fileNames) {
		if (!Files.isDirectory(folder())) return;
		try (DirectoryStream<Path> saved = Files.newDirectoryStream(folder(), "*" + ENDING)) {
			for (Path file : saved) {
				if (!fileNames.contains(file.getFileName().toString())) Files.deleteIfExists(file);
			}
		} catch (IOException error) {
			Dyeluxe.LOGGER.warn("[Dyeluxe] Could not tidy the badge pictures", error);
		}
	}
}
