package com.dyeluxe.badge.upload;

import java.util.regex.Pattern;

record UploadedPicture(String file, int width, int height) {
	private static final Pattern FILE = Pattern.compile("[0-9a-f]{64}");
	private static final int WIDEST = 80;
	private static final int ONLY_HEIGHT = 40;

	boolean isAllowed() {
		return FILE.matcher(file).matches() && width >= 1 && width <= WIDEST && height == ONLY_HEIGHT;
	}

	String fileName() {
		return file + PictureFiles.ENDING;
	}
}
