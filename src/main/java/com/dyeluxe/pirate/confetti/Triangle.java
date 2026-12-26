package com.dyeluxe.pirate.confetti;

public record Triangle(Spot first, Spot second, Spot third) {
	Triangle towards(Triangle other, double amount) {
		return new Triangle(first.towards(other.first, amount), second.towards(other.second, amount),
				third.towards(other.third, amount));
	}

	public boolean isFlipped() {
		double secondAcross = second.across() - first.across();
		double secondDown = second.down() - first.down();
		double thirdAcross = third.across() - first.across();
		double thirdDown = third.down() - first.down();
		return secondAcross * thirdDown < secondDown * thirdAcross;
	}

	public Triangle flipped() {
		return new Triangle(first, third, second);
	}
}
