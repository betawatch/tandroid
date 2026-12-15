// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vk1 b;

    public /* synthetic */ zj1(vk1 vk1Var, byte b) {
        this.a = b;
        this.b = vk1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        vk1 vk1Var = this.b;
        switch (b) {
            case 0:
                v11.u(vk1Var.getContext(), fi6.M0(2131748115, null));
                break;
            case 1:
                v11.u(vk1Var.getContext(), fi6.M0(2131748081, null));
                break;
            case 2:
                pjc pjcVar = vk1Var.X0;
                if (pjcVar != null) {
                    boolean z = vk1Var.f0;
                    pjcVar.h3.O((vk1Var.R0 != -1) == vk1Var.a1.a());
                    if (z && vk1Var.R0 != -1) {
                        vk1Var.a();
                        break;
                    }
                }
                break;
            case 3:
                vk1Var.k1 = vk1Var.j1;
                break;
            case 4:
                vk1Var.J0.setLoading(false);
                break;
            case 5:
                vk1Var.Y0.setVisibility(8);
                break;
            case 6:
                vk1Var.Y0.setVisibility(8);
                break;
            default:
                int i = vk1Var.o0;
                bm.r(vk1Var.s1);
                if (vk1Var.j1 != vk1Var.k1) {
                    TLRPC.TL_channels_restrictSponsoredMessages tL_channels_restrictSponsoredMessages = new TLRPC.TL_channels_restrictSponsoredMessages();
                    tL_channels_restrictSponsoredMessages.channel = ij7.s1(i).h1(-vk1Var.p0);
                    tL_channels_restrictSponsoredMessages.restricted = vk1Var.j1;
                    ConnectionsManager.getInstance(i).sendRequest(tL_channels_restrictSponsoredMessages, new dk1(vk1Var, objArr == true ? 1 : 0));
                    break;
                }
                break;
        }
    }
}
