// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class vbc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wbc b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ i71 d;
    public final /* synthetic */ TLRPC.TL_error e;

    public /* synthetic */ vbc(wbc wbcVar, TLObject tLObject, i71 i71Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = wbcVar;
        this.c = tLObject;
        this.d = i71Var;
        this.e = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        i71 i71Var = this.d;
        wbc wbcVar = this.b;
        switch (b) {
            case 0:
                xbc xbcVar = wbcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    xbcVar.getClass();
                    r1 = false;
                }
                i71Var.a(Boolean.valueOf(r1));
                xbcVar.getClass();
                break;
            case 1:
                xbc xbcVar2 = wbcVar.i;
                boolean z = tLObject instanceof TLRPC.Updates;
                if (z) {
                    ye7.t1(xbcVar2.a).Z3((TLRPC.Updates) tLObject, false);
                }
                y41.a(xbcVar2.a).b();
                i71Var.a(Boolean.valueOf(z && tL_error == null));
                break;
            default:
                xbc xbcVar3 = wbcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    xbcVar3.getClass();
                    r1 = false;
                }
                i71Var.a(Boolean.valueOf(r1));
                xbcVar3.getClass();
                break;
        }
    }

    public /* synthetic */ vbc(wbc wbcVar, i71 i71Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = wbcVar;
        this.d = i71Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
