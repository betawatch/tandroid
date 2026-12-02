// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class ydc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zdc b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ u61 d;
    public final /* synthetic */ TLRPC.TL_error e;

    public /* synthetic */ ydc(zdc zdcVar, TLObject tLObject, u61 u61Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = zdcVar;
        this.c = tLObject;
        this.d = u61Var;
        this.e = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        u61 u61Var = this.d;
        zdc zdcVar = this.b;
        switch (b) {
            case 0:
                aec aecVar = zdcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    aecVar.getClass();
                    r1 = false;
                }
                u61Var.a(Boolean.valueOf(r1));
                aecVar.getClass();
                break;
            case 1:
                aec aecVar2 = zdcVar.i;
                boolean z = tLObject instanceof TLRPC.Updates;
                if (z) {
                    fg7.s1(aecVar2.a).Y3((TLRPC.Updates) tLObject, false);
                }
                k41.a(aecVar2.a).b();
                u61Var.a(Boolean.valueOf(z && tL_error == null));
                break;
            default:
                aec aecVar3 = zdcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    aecVar3.getClass();
                    r1 = false;
                }
                u61Var.a(Boolean.valueOf(r1));
                aecVar3.getClass();
                break;
        }
    }

    public /* synthetic */ ydc(zdc zdcVar, u61 u61Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = zdcVar;
        this.d = u61Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
