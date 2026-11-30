// default package

import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wt8 extends wu8 {
    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        nl nlVar;
        super.dispatchDraw(canvas);
        wl wlVar = this.e;
        if (wlVar == null || (nlVar = wlVar.k) == null) {
            return;
        }
        nlVar.w0(false);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!getImageReceiver().E()) {
            accessibilityNodeInfo.setVisibleToUser(false);
            return;
        }
        accessibilityNodeInfo.setText(xd6.M0(2131754793, null));
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, xd6.M0(2131747536, null)));
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, xd6.M0(2131754813, null)));
    }
}
