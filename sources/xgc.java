// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class xgc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ygc b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ r71 d;
    public final /* synthetic */ TLRPC.TL_error e;

    public /* synthetic */ xgc(ygc ygcVar, TLObject tLObject, r71 r71Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = ygcVar;
        this.c = tLObject;
        this.d = r71Var;
        this.e = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        r71 r71Var = this.d;
        ygc ygcVar = this.b;
        switch (b) {
            case 0:
                zgc zgcVar = ygcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    zgcVar.getClass();
                    r1 = false;
                }
                r71Var.a(Boolean.valueOf(r1));
                zgcVar.getClass();
                break;
            case 1:
                zgc zgcVar2 = ygcVar.i;
                boolean z = tLObject instanceof TLRPC.Updates;
                if (z) {
                    li7.s1(zgcVar2.a).Z3((TLRPC.Updates) tLObject, false);
                }
                h51.a(zgcVar2.a).b();
                r71Var.a(Boolean.valueOf(z && tL_error == null));
                break;
            default:
                zgc zgcVar3 = ygcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    zgcVar3.getClass();
                    r1 = false;
                }
                r71Var.a(Boolean.valueOf(r1));
                zgcVar3.getClass();
                break;
        }
    }

    public /* synthetic */ xgc(ygc ygcVar, r71 r71Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = ygcVar;
        this.d = r71Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
