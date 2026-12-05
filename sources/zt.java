// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class zt implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ nt7 d;

    public /* synthetic */ zt(kh7 kh7Var, long j, int i) {
        this.d = kh7Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        nt7 nt7Var = this.d;
        switch (b) {
            case 0:
                pl.e3(new fc7((o) nt7Var, tLObject, this.c, this.b, (byte) 2));
                break;
            default:
                kh7 kh7Var = (kh7) nt7Var;
                kh7Var.k5.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    kh7Var.Z3((TLRPC.Updates) tLObject, false);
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
