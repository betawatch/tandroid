// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class yt implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ zr7 d;

    public /* synthetic */ yt(yg7 yg7Var, long j, int i) {
        this.d = yg7Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        zr7 zr7Var = this.d;
        switch (b) {
            case 0:
                ol.d3(new tb7((o) zr7Var, tLObject, this.c, this.b, (byte) 2));
                break;
            default:
                yg7 yg7Var = (yg7) zr7Var;
                yg7Var.i5.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    yg7Var.X3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ yt(o oVar, int i, long j) {
        this.d = oVar;
        this.c = i;
        this.b = j;
    }
}
