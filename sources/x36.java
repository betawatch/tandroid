// default package

import android.os.Bundle;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class x36 extends p71 {
    public final /* synthetic */ om3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x36(Bundle bundle, om3 om3Var) {
        super(bundle);
        this.f = om3Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (!z || z2) {
            return;
        }
        this.f.removeSelfFromStack();
    }
}
