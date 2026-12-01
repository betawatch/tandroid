// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class wdc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xdc b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ u61 d;
    public final /* synthetic */ TLRPC.TL_error e;

    public /* synthetic */ wdc(xdc xdcVar, TLObject tLObject, u61 u61Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = xdcVar;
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
        xdc xdcVar = this.b;
        switch (b) {
            case 0:
                ydc ydcVar = xdcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    ydcVar.getClass();
                    r1 = false;
                }
                u61Var.a(Boolean.valueOf(r1));
                ydcVar.getClass();
                break;
            case 1:
                ydc ydcVar2 = xdcVar.i;
                boolean z = tLObject instanceof TLRPC.Updates;
                if (z) {
                    fg7.s1(ydcVar2.a).Y3((TLRPC.Updates) tLObject, false);
                }
                k41.a(ydcVar2.a).b();
                u61Var.a(Boolean.valueOf(z && tL_error == null));
                break;
            default:
                ydc ydcVar3 = xdcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    ydcVar3.getClass();
                    r1 = false;
                }
                u61Var.a(Boolean.valueOf(r1));
                ydcVar3.getClass();
                break;
        }
    }

    public /* synthetic */ wdc(xdc xdcVar, u61 u61Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = xdcVar;
        this.d = u61Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
