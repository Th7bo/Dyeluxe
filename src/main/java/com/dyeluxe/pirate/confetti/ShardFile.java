package com.dyeluxe.pirate.confetti;

import com.dyeluxe.file.ModFile;

import java.util.List;
import java.util.Scanner;

public final class ShardFile {
	private static final String FILE = "confetti.txt";
	private static final String TITLE = "===";

	private ShardFile() {}

	public static List<Shard> read() {
		return ModFile.lines(FILE).stream()
				.filter(line -> !line.isBlank() && !line.startsWith(TITLE))
				.map(ShardFile::readShard)
				.toList();
	}

	private static Shard readShard(String line) {
		Scanner numbers = new Scanner(line.replace('|', ' '));
		return new Shard(readSpot(numbers), readSpot(numbers), readSpot(numbers), readTriangle(numbers), readTriangle(numbers),
				readNumber(numbers), readNumber(numbers), readNumber(numbers));
	}

	private static Triangle readTriangle(Scanner numbers) {
		return new Triangle(readSpot(numbers), readSpot(numbers), readSpot(numbers));
	}

	private static Spot readSpot(Scanner numbers) {
		return new Spot(readNumber(numbers), readNumber(numbers));
	}

	private static double readNumber(Scanner numbers) {
		return Double.parseDouble(numbers.next());
	}
}
