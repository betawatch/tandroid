// default package

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ph6 b;

    public /* synthetic */ zg6(ph6 ph6Var, byte b) {
        this.a = b;
        this.b = ph6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ph6 ph6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.R() != null) {
                    wi0 wi0Var = new wi0();
                    wi0Var.a = true;
                    ph6Var.E2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), wi0Var);
                    break;
                }
                break;
            case 1:
                ph6Var.r2.h(ph6Var.V1, false);
                ph6Var.g1();
                break;
            case 2:
                HashSet hashSet = ph6Var.s2;
                b61 Y = b61.Y();
                if (Y != null) {
                    y50.w(hashSet.size() == 1 ? uo6.a0(null, null, 2131748785, h03.p((TLRPC.User) hashSet.iterator().next())) : uo6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size())), Y, R.raw.voip_invite, 36);
                    break;
                }
                break;
            case 3:
                d81 d81Var = ph6Var.M2;
                TLRPC.ChatFull P0 = cq7.w1(ph6Var.a).P0(-ph6Var.U1);
                d81Var.c(Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0), false);
                break;
            default:
                if (fh2.N(ph6Var.a1())) {
                    if (ph6Var.y2.getParent() != null) {
                        ((ViewGroup) ph6Var.y2.getParent()).removeView(ph6Var.y2);
                    }
                    wb wbVar = ph6Var.F2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) ph6Var.F2.getParent()).removeView(ph6Var.F2);
                    }
                    ph6Var.m1.setPadding(0, 0, 0, 0);
                    break;
                }
                break;
        }
    }
}
