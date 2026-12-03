// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aa8 b;

    public /* synthetic */ yc6(aa8 aa8Var, byte b) {
        this.a = b;
        this.b = aa8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aa8 aa8Var = this.b;
        switch (b) {
            case 0:
                aa8Var.a();
                break;
            case 1:
                if (aa8Var.P != null && !aa8Var.V) {
                    ol.r(aa8Var.W);
                    aa8Var.V = true;
                    TL_phone.getGroupCallStars getgroupcallstars = new TL_phone.getGroupCallStars();
                    getgroupcallstars.call = aa8Var.P;
                    ConnectionsManager.getInstance(aa8Var.O).sendRequestTyped(getgroupcallstars, new pc((byte) 0), new gg2(aa8Var, getgroupcallstars, (byte) 27));
                    break;
                }
                break;
            case 2:
                ol.r(aa8Var.e0);
                t31 t31Var = aa8Var.a0;
                if (t31Var != null) {
                    t31Var.b();
                    aa8Var.a0 = null;
                }
                long j = aa8Var.S;
                if (j <= 0) {
                    aa8Var.i();
                    break;
                } else {
                    aa8Var.S = 0L;
                    aa8Var.T = true;
                    aa8Var.n(new TLRPC.TL_textWithEntities(), j);
                    break;
                }
            default:
                aa8Var.e.O(true);
                aa8Var.n.O(true);
                break;
        }
    }
}
