// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class zt implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ as7 d;

    public /* synthetic */ zt(ah7 ah7Var, long j, int i) {
        this.d = ah7Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        as7 as7Var = this.d;
        switch (b) {
            case 0:
                pl.e3(new ub7((o) as7Var, tLObject, this.c, this.b, (byte) 2));
                break;
            default:
                ah7 ah7Var = (ah7) as7Var;
                ah7Var.k5.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    ah7Var.Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ zt(o oVar, int i, long j) {
        this.d = oVar;
        this.c = i;
        this.b = j;
    }
}
