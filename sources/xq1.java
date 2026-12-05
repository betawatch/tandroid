// default package

import android.app.Activity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xq1 extends em1 {
    public final /* synthetic */ bw1 z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xq1(bw1 bw1Var, hvb hvbVar, Activity activity) {
        super(hvbVar, activity, false);
        this.z2 = bw1Var;
    }

    @Override // em1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        bw1 bw1Var = this.z2;
        j0(bw1Var.g1.getY() + y, bw1Var.m1.getBackgroundSizeY());
    }
}
