// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yl6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tk8 b;

    public /* synthetic */ yl6(tk8 tk8Var, byte b) {
        this.a = b;
        this.b = tk8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tk8 tk8Var = this.b;
        switch (b) {
            case 0:
                tk8Var.a();
                break;
            case 1:
                if (tk8Var.S != null && !tk8Var.b0) {
                    an.r(tk8Var.c0);
                    tk8Var.b0 = true;
                    ted tedVar = new ted();
                    tedVar.call = tk8Var.S;
                    ConnectionsManager.getInstance(tk8Var.R).sendRequestTyped(tedVar, new oc((byte) 0), new ui2(tk8Var, tedVar, (byte) 28));
                    break;
                }
                break;
            case 2:
                an.r(tk8Var.h0);
                p51 p51Var = tk8Var.d0;
                if (p51Var != null) {
                    p51Var.b();
                    tk8Var.d0 = null;
                }
                long j = tk8Var.V;
                if (j <= 0) {
                    tk8Var.i();
                    break;
                } else {
                    tk8Var.V = 0L;
                    tk8Var.W = true;
                    tk8Var.n(new TLRPC.TL_textWithEntities(), j);
                    break;
                }
            default:
                tk8Var.e.O(true);
                tk8Var.n.O(true);
                break;
        }
    }
}
