// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class xic implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yic b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ u71 d;
    public final /* synthetic */ TLRPC.TL_error e;

    public /* synthetic */ xic(yic yicVar, TLObject tLObject, u71 u71Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = yicVar;
        this.c = tLObject;
        this.d = u71Var;
        this.e = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        u71 u71Var = this.d;
        yic yicVar = this.b;
        switch (b) {
            case 0:
                zic zicVar = yicVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    zicVar.getClass();
                    r1 = false;
                }
                u71Var.a(Boolean.valueOf(r1));
                zicVar.getClass();
                break;
            case 1:
                zic zicVar2 = yicVar.i;
                boolean z = tLObject instanceof TLRPC.Updates;
                if (z) {
                    lj7.s1(zicVar2.a).Z3((TLRPC.Updates) tLObject, false);
                }
                h51.a(zicVar2.a).b();
                u71Var.a(Boolean.valueOf(z && tL_error == null));
                break;
            default:
                zic zicVar3 = yicVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    zicVar3.getClass();
                    r1 = false;
                }
                u71Var.a(Boolean.valueOf(r1));
                zicVar3.getClass();
                break;
        }
    }

    public /* synthetic */ xic(yic yicVar, u71 u71Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = yicVar;
        this.d = u71Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
