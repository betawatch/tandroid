// default package

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wa6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kb6 b;

    public /* synthetic */ wa6(kb6 kb6Var, byte b) {
        this.a = b;
        this.b = kb6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kb6 kb6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.R() != null) {
                    ai0 ai0Var = new ai0();
                    ai0Var.a = true;
                    kb6Var.E2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), ai0Var);
                    break;
                }
                break;
            case 1:
                kb6Var.r2.h(kb6Var.V1, false);
                kb6Var.g1();
                break;
            case 2:
                HashSet hashSet = kb6Var.s2;
                v41 Y = v41.Y();
                if (Y != null) {
                    h50.w(hashSet.size() == 1 ? fj6.a0(null, null, 2131748785, jx2.n((k2d) hashSet.iterator().next())) : fj6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size())), Y, R.raw.voip_invite, 36);
                    break;
                }
                break;
            case 3:
                w61 w61Var = kb6Var.M2;
                dxb P0 = mk7.w1(kb6Var.a).P0(-kb6Var.U1);
                w61Var.c(Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0), false);
                break;
            default:
                if (qe2.N(kb6Var.a1())) {
                    if (kb6Var.y2.getParent() != null) {
                        ((ViewGroup) kb6Var.y2.getParent()).removeView(kb6Var.y2);
                    }
                    ub ubVar = kb6Var.F2;
                    if (ubVar != null && ubVar.getParent() != null) {
                        ((ViewGroup) kb6Var.F2.getParent()).removeView(kb6Var.F2);
                    }
                    kb6Var.m1.setPadding(0, 0, 0, 0);
                    break;
                }
                break;
        }
    }
}
