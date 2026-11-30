// default package

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o56 b;

    public /* synthetic */ y46(o56 o56Var, byte b) {
        this.a = b;
        this.b = o56Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o56 o56Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    bg0 bg0Var = new bg0();
                    bg0Var.a = true;
                    o56Var.F2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), bg0Var);
                    break;
                }
                break;
            case 1:
                o56Var.s2.h(o56Var.W1, false);
                o56Var.l1();
                break;
            case 2:
                HashSet hashSet = o56Var.t2;
                e31 Y = e31.Y();
                if (Y != null) {
                    b00.v(hashSet.size() == 1 ? sc6.a0(null, null, 2131748889, uv2.p((TLRPC.User) hashSet.iterator().next())) : sc6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size())), Y, R.raw.voip_invite, 36);
                    break;
                }
                break;
            case 3:
                d51 d51Var = o56Var.N2;
                TLRPC.ChatFull N0 = ce7.s1(o56Var.a).N0(-o56Var.V1);
                d51Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                break;
            default:
                if (fd2.N(o56Var.f1())) {
                    if (o56Var.z2.getParent() != null) {
                        ((ViewGroup) o56Var.z2.getParent()).removeView(o56Var.z2);
                    }
                    sb sbVar = o56Var.G2;
                    if (sbVar != null && sbVar.getParent() != null) {
                        ((ViewGroup) o56Var.G2.getParent()).removeView(o56Var.G2);
                    }
                    o56Var.n1.setPadding(0, 0, 0, 0);
                    break;
                }
                break;
        }
    }
}
