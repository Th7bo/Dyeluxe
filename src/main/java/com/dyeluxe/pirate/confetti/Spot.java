package com.dyeluxe.pirate.confetti;

public record Spot(double across, double down) {
	Spot towards(Spot other, double amount) {
		return new Spot(across + (other.across - across) * amount, down + (other.down - down) * amount);
	}
}
