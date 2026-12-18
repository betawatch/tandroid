// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk8 b;

    public /* synthetic */ xk6(mk8 mk8Var, byte b) {
        this.a = b;
        this.b = mk8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mk8 mk8Var = this.b;
        switch (b) {
            case 0:
                mk8Var.a();
                break;
            case 1:
                if (mk8Var.S != null && !mk8Var.b0) {
                    cm.r(mk8Var.c0);
                    mk8Var.b0 = true;
                    TL_phone.getGroupCallStars getgroupcallstars = new TL_phone.getGroupCallStars();
                    getgroupcallstars.call = mk8Var.S;
                    ConnectionsManager.getInstance(mk8Var.R).sendRequestTyped(getgroupcallstars, new tc((byte) 0), new ai2(mk8Var, getgroupcallstars, (byte) 26));
                    break;
                }
                break;
            case 2:
                cm.r(mk8Var.h0);
                w41 w41Var = mk8Var.d0;
                if (w41Var != null) {
                    w41Var.b();
                    mk8Var.d0 = null;
                }
                long j = mk8Var.V;
                if (j <= 0) {
                    mk8Var.i();
                    break;
                } else {
                    mk8Var.V = 0L;
                    mk8Var.W = true;
                    mk8Var.n(new TLRPC.TL_textWithEntities(), j);
                    break;
                }
            default:
                mk8Var.e.O(true);
                mk8Var.n.O(true);
                break;
        }
    }
}
