// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class yt implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ as7 d;

    public /* synthetic */ yt(zg7 zg7Var, long j, int i) {
        this.d = zg7Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        as7 as7Var = this.d;
        switch (b) {
            case 0:
                ol.d3(new ub7((o) as7Var, tLObject, this.c, this.b, (byte) 2));
                break;
            default:
                zg7 zg7Var = (zg7) as7Var;
                zg7Var.i5.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    zg7Var.X3((TLRPC.Updates) tLObject, false);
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
