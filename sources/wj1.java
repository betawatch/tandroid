// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sk1 b;

    public /* synthetic */ wj1(sk1 sk1Var, byte b) {
        this.a = b;
        this.b = sk1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        sk1 sk1Var = this.b;
        switch (b) {
            case 0:
                v11.u(sk1Var.getContext(), jh6.M0(2131748131, null));
                break;
            case 1:
                v11.u(sk1Var.getContext(), jh6.M0(2131748097, null));
                break;
            case 2:
                whc whcVar = sk1Var.X0;
                if (whcVar != null) {
                    boolean z = sk1Var.f0;
                    whcVar.h3.O((sk1Var.R0 != -1) == sk1Var.a1.a());
                    if (z && sk1Var.R0 != -1) {
                        sk1Var.a();
                        break;
                    }
                }
                break;
            case 3:
                sk1Var.k1 = sk1Var.j1;
                break;
            case 4:
                sk1Var.J0.setLoading(false);
                break;
            case 5:
                sk1Var.Y0.setVisibility(8);
                break;
            case 6:
                sk1Var.Y0.setVisibility(8);
                break;
            default:
                int i = sk1Var.o0;
                am.r(sk1Var.s1);
                if (sk1Var.j1 != sk1Var.k1) {
                    TLRPC.TL_channels_restrictSponsoredMessages tL_channels_restrictSponsoredMessages = new TLRPC.TL_channels_restrictSponsoredMessages();
                    tL_channels_restrictSponsoredMessages.channel = li7.s1(i).h1(-sk1Var.p0);
                    tL_channels_restrictSponsoredMessages.restricted = sk1Var.j1;
                    ConnectionsManager.getInstance(i).sendRequest(tL_channels_restrictSponsoredMessages, new ak1(sk1Var, objArr == true ? 1 : 0));
                    break;
                }
                break;
        }
    }
}
