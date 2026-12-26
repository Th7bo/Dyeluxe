package com.dyeluxe.pirate.confetti;

public record Shard(Spot starts, Spot flies, Spot bends, Triangle first, Triangle last,
		double firstLight, double lastLight, double pale) {
	public double middleX(double travelled) {
		return starts.across() + flies.across() * travelled + bends.across() * travelled * travelled;
	}

	public double middleY(double travelled) {
		return starts.down() + flies.down() * travelled + bends.down() * travelled * travelled;
	}

	public Triangle triangle(double changed) {
		return first.towards(last, changed);
	}

	public double light(double changed) {
		return firstLight + (lastLight - firstLight) * changed;
	}
}
