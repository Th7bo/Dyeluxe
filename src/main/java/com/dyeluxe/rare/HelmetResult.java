package com.dyeluxe.rare;

import com.dyeluxe.totem.PopMode;

public record HelmetResult(RareDrop drop, boolean doubled) {
	PopMode mode() {
		return doubled ? PopMode.DOUBLED : PopMode.DELETED;
	}
}
