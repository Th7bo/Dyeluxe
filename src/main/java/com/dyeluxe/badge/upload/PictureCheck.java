package com.dyeluxe.badge.upload;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

final class PictureCheck {
	private static final long PNG_START = 0x89504E470D0A1A0AL;
	private static final int SIZE_CHUNK = 0x49484452;
	private static final int SIZE_CHUNK_AT = 12;
	private static final int WIDTH_AT = 16;
	private static final int HEIGHT_AT = 20;
	private static final int HEADER_LENGTH = 24;

	private PictureCheck() {}

	static void check(byte[] png, UploadedPicture picture) throws IOException {
		if (png.length > PictureFiles.BIGGEST_FILE) throw new IOException("picture is too big");
		if (!fingerprint(png).equals(picture.file())) throw new IOException("picture is not the listed one");
		if (png.length < HEADER_LENGTH) throw new IOException("picture is cut off");
		ByteBuffer header = ByteBuffer.wrap(png);
		if (header.getLong(0) != PNG_START || header.getInt(SIZE_CHUNK_AT) != SIZE_CHUNK) {
			throw new IOException("picture is not a PNG");
		}
		if (header.getInt(WIDTH_AT) != picture.width() || header.getInt(HEIGHT_AT) != picture.height()) {
			throw new IOException("picture has the wrong size");
		}
	}

	private static String fingerprint(byte[] png) {
		try {
			return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(png));
		} catch (NoSuchAlgorithmException impossible) {
			throw new IllegalStateException(impossible);
		}
	}
}
