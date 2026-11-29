// default package

import android.app.Activity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yt1 extends ei5 {
    public final /* synthetic */ zv1 X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yt1(zv1 zv1Var, Activity activity) {
        super(activity, 3);
        this.X0 = zv1Var;
    }

    @Override // ei5, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - hm.L(120.0f)) + this.X0.R1);
    }
}
