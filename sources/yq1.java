// default package

import android.app.Activity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class yq1 extends fm1 {
    public final /* synthetic */ cw1 z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq1(cw1 cw1Var, stb stbVar, Activity activity) {
        super(stbVar, activity, false);
        this.z2 = cw1Var;
    }

    @Override // fm1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        cw1 cw1Var = this.z2;
        k0(cw1Var.g1.getY() + y, cw1Var.m1.getBackgroundSizeY());
    }
}
