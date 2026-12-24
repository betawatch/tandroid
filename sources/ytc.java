// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class ytc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ztc b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ l91 d;
    public final /* synthetic */ TLRPC.TL_error e;

    public /* synthetic */ ytc(ztc ztcVar, TLObject tLObject, l91 l91Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = ztcVar;
        this.c = tLObject;
        this.d = l91Var;
        this.e = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        l91 l91Var = this.d;
        ztc ztcVar = this.b;
        switch (b) {
            case 0:
                auc aucVar = ztcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    aucVar.getClass();
                    r1 = false;
                }
                l91Var.a(Boolean.valueOf(r1));
                aucVar.getClass();
                break;
            case 1:
                auc aucVar2 = ztcVar.i;
                boolean z = tLObject instanceof TLRPC.Updates;
                if (z) {
                    pq7.v1(aucVar2.a).d4((TLRPC.Updates) tLObject, false);
                }
                y61.a(aucVar2.a).b();
                l91Var.a(Boolean.valueOf(z && tL_error == null));
                break;
            default:
                auc aucVar3 = ztcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    aucVar3.getClass();
                    r1 = false;
                }
                l91Var.a(Boolean.valueOf(r1));
                aucVar3.getClass();
                break;
        }
    }

    public /* synthetic */ ytc(ztc ztcVar, l91 l91Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = ztcVar;
        this.d = l91Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
