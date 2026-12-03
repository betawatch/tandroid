// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class xq1 extends ob2 {
    public final /* synthetic */ cw1 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xq1(cw1 cw1Var, Activity activity, int i, TLRPC.Document document, stb stbVar) {
        super(activity, i, document, stbVar);
        this.N = cw1Var;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        cw1 cw1Var = this.N;
        float y2 = cw1Var.g1.getY() + y;
        this.K = cw1Var.m1.getBackgroundSizeY();
        this.J = y2;
    }
}
