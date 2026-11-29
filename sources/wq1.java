// default package

import android.app.Activity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wq1 extends dm1 {
    public final /* synthetic */ zv1 z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wq1(zv1 zv1Var, wqb wqbVar, Activity activity) {
        super(wqbVar, activity, false);
        this.z2 = zv1Var;
    }

    @Override // dm1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        zv1 zv1Var = this.z2;
        k0(zv1Var.g1.getY() + y, zv1Var.m1.getBackgroundSizeY());
    }
}
