// default package

import android.os.Bundle;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class y26 extends m71 {
    public final /* synthetic */ am3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y26(Bundle bundle, am3 am3Var) {
        super(bundle);
        this.f = am3Var;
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
