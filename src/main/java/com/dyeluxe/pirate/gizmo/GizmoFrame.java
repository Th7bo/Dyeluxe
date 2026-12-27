package com.dyeluxe.pirate.gizmo;

import com.dyeluxe.pirate.shape.PopupColours;
import com.dyeluxe.pirate.timeline.GizmoMotion;
import com.dyeluxe.pirate.timeline.PopupPace;

final class GizmoFrame {
	final PopupColours colours;
	double seconds;
	double sinceBreak;
	double fade;

	GizmoFrame(PopupColours colours) {
		this.colours = colours;
	}

	void moveTo(double shownFor) {
		seconds = shownFor;
		sinceBreak = shownFor - PopupPace.GIZMO.clock().breaksAt();
		fade = GizmoMotion.fade(shownFor);
	}
}
