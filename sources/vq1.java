// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vq1 extends nb2 {
    public final /* synthetic */ bw1 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vq1(bw1 bw1Var, Activity activity, int i, TLRPC.Document document, rtb rtbVar) {
        super(activity, i, document, rtbVar);
        this.N = bw1Var;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        bw1 bw1Var = this.N;
        float y2 = bw1Var.g1.getY() + y;
        this.K = bw1Var.m1.getBackgroundSizeY();
        this.J = y2;
    }
}
