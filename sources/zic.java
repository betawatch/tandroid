// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class zic implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ajc b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ u71 d;
    public final /* synthetic */ TLRPC.TL_error e;

    public /* synthetic */ zic(ajc ajcVar, TLObject tLObject, u71 u71Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = ajcVar;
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
        ajc ajcVar = this.b;
        switch (b) {
            case 0:
                bjc bjcVar = ajcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    bjcVar.getClass();
                    r1 = false;
                }
                u71Var.a(Boolean.valueOf(r1));
                bjcVar.getClass();
                break;
            case 1:
                bjc bjcVar2 = ajcVar.i;
                boolean z = tLObject instanceof TLRPC.Updates;
                if (z) {
                    mj7.s1(bjcVar2.a).Z3((TLRPC.Updates) tLObject, false);
                }
                h51.a(bjcVar2.a).b();
                u71Var.a(Boolean.valueOf(z && tL_error == null));
                break;
            default:
                bjc bjcVar3 = ajcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    bjcVar3.getClass();
                    r1 = false;
                }
                u71Var.a(Boolean.valueOf(r1));
                bjcVar3.getClass();
                break;
        }
    }

    public /* synthetic */ zic(ajc ajcVar, u71 u71Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = ajcVar;
        this.d = u71Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
