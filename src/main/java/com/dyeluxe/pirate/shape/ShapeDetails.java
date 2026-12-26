package com.dyeluxe.pirate.shape;

public record ShapeDetails(double first, double second, double third) {
	public static final ShapeDetails NONE = new ShapeDetails(0, 0, 0);

	public static ShapeDetails card(double charge, double bulge) {
		return new ShapeDetails(charge, bulge, 0);
	}

	public static ShapeDetails ring(double inner, double outer) {
		return new ShapeDetails(inner, outer, 0);
	}

	public static ShapeDetails flash(double halfLength) {
		return new ShapeDetails(halfLength, 0, 0);
	}

	public static ShapeDetails nameGlow(double halfWidth, double halfHeight) {
		return new ShapeDetails(halfWidth, halfHeight, 0);
	}

	public static ShapeDetails streak(double length) {
		return new ShapeDetails(length, 0, 0);
	}
}
