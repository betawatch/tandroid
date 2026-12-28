// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qd8 b;

    public /* synthetic */ vf6(qd8 qd8Var, byte b) {
        this.a = b;
        this.b = qd8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qd8 qd8Var = this.b;
        switch (b) {
            case 0:
                qd8Var.a();
                break;
            case 1:
                if (qd8Var.S != null && !qd8Var.b0) {
                    nm.r(qd8Var.c0);
                    qd8Var.b0 = true;
                    b8e b8eVar = new b8e();
                    b8eVar.call = qd8Var.S;
                    ConnectionsManager.getInstance(qd8Var.R).sendRequestTyped(b8eVar, new lc((byte) 0), new jg2(qd8Var, b8eVar, (byte) 28));
                    break;
                }
                break;
            case 2:
                nm.r(qd8Var.h0);
                n41 n41Var = qd8Var.d0;
                if (n41Var != null) {
                    n41Var.b();
                    qd8Var.d0 = null;
                }
                long j = qd8Var.V;
                if (j <= 0) {
                    qd8Var.i();
                    break;
                } else {
                    qd8Var.V = 0L;
                    qd8Var.W = true;
                    qd8Var.n(new TLRPC.TL_textWithEntities(), j);
                    break;
                }
            default:
                qd8Var.e.O(true);
                qd8Var.n.O(true);
                break;
        }
    }
}
