// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fi7 b;

    public /* synthetic */ yv1(eqa eqaVar, fi7 fi7Var) {
        this.a = (byte) 2;
        this.b = fi7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        fi7 fi7Var = this.b;
        switch (b) {
            case 0:
                fi7Var.q = false;
                break;
            case 1:
                rnc.f(fi7Var);
                break;
            case 2:
                if (fi7Var != null && (message = fi7Var.k) != null) {
                    message.reqId = 0;
                    break;
                }
                break;
            case 3:
                i70 i70Var = (i70) l8c.Y4.remove(fi7Var);
                if (i70Var != null) {
                    i70Var.i = null;
                    break;
                }
                break;
            default:
                j38.f(fi7Var.K1).k(j38.C1, fi7Var);
                break;
        }
    }

    public /* synthetic */ yv1(fi7 fi7Var, byte b) {
        this.a = b;
        this.b = fi7Var;
    }
}
