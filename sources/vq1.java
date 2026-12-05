// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vq1 extends nb2 {
    public final /* synthetic */ bw1 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vq1(bw1 bw1Var, Activity activity, int i, TLRPC.Document document, hvb hvbVar) {
        super(activity, i, document, hvbVar);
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
