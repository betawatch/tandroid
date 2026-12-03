// default package

import android.app.Activity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class xq1 extends em1 {
    public final /* synthetic */ bw1 z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xq1(bw1 bw1Var, rtb rtbVar, Activity activity) {
        super(rtbVar, activity, false);
        this.z2 = bw1Var;
    }

    @Override // em1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        bw1 bw1Var = this.z2;
        k0(bw1Var.g1.getY() + y, bw1Var.m1.getBackgroundSizeY());
    }
}
