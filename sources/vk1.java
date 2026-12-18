// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vk1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl1 b;

    public /* synthetic */ vk1(rl1 rl1Var, byte b) {
        this.a = b;
        this.b = rl1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        rl1 rl1Var = this.b;
        switch (b) {
            case 0:
                l21.u(rl1Var.getContext(), on6.M0(2131748079, null));
                break;
            case 1:
                l21.u(rl1Var.getContext(), on6.M0(2131748045, null));
                break;
            case 2:
                qsc qscVar = rl1Var.a1;
                if (qscVar != null) {
                    boolean z = rl1Var.i0;
                    qscVar.k3.O((rl1Var.U0 != -1) == rl1Var.d1.a());
                    if (z && rl1Var.U0 != -1) {
                        rl1Var.a();
                        break;
                    }
                }
                break;
            case 3:
                rl1Var.n1 = rl1Var.m1;
                break;
            case 4:
                rl1Var.M0.setLoading(false);
                break;
            case 5:
                rl1Var.b1.setVisibility(8);
                break;
            case 6:
                rl1Var.b1.setVisibility(8);
                break;
            default:
                int i = rl1Var.r0;
                cm.r(rl1Var.v1);
                if (rl1Var.m1 != rl1Var.n1) {
                    TLRPC.TL_channels_restrictSponsoredMessages tL_channels_restrictSponsoredMessages = new TLRPC.TL_channels_restrictSponsoredMessages();
                    tL_channels_restrictSponsoredMessages.channel = ep7.s1(i).h1(-rl1Var.s0);
                    tL_channels_restrictSponsoredMessages.restricted = rl1Var.m1;
                    ConnectionsManager.getInstance(i).sendRequest(tL_channels_restrictSponsoredMessages, new zk1(rl1Var, objArr == true ? 1 : 0));
                    break;
                }
                break;
        }
    }
}
