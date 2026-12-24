// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_channels_restrictSponsoredMessages;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
                s11.u(sk1Var.getContext(), wi6.M0(2131748066, null));
                break;
            case 1:
                s11.u(sk1Var.getContext(), wi6.M0(2131748032, null));
                break;
            case 2:
                pmc pmcVar = sk1Var.X0;
                if (pmcVar != null) {
                    boolean z = sk1Var.f0;
                    pmcVar.g3.O((sk1Var.R0 != -1) == sk1Var.a1.a());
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
                bm.r(sk1Var.s1);
                if (sk1Var.j1 != sk1Var.k1) {
                    TLMethod_channels_restrictSponsoredMessages tLMethod_channels_restrictSponsoredMessages = new TLMethod_channels_restrictSponsoredMessages();
                    tLMethod_channels_restrictSponsoredMessages.channel = pk7.u1(i).h1(-sk1Var.p0);
                    tLMethod_channels_restrictSponsoredMessages.restricted = sk1Var.j1;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_channels_restrictSponsoredMessages, new ak1(sk1Var, objArr == true ? 1 : 0));
                    break;
                }
                break;
        }
    }
}
