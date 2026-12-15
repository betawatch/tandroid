// default package

import android.os.Bundle;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class z36 extends p71 {
    public final /* synthetic */ om3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z36(Bundle bundle, om3 om3Var) {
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
