// default package

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o76 b;

    public /* synthetic */ y66(o76 o76Var, byte b) {
        this.a = b;
        this.b = o76Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o76 o76Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    lg0 lg0Var = new lg0();
                    lg0Var.a = true;
                    o76Var.B2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), lg0Var);
                    break;
                }
                break;
            case 1:
                o76Var.o2.h(o76Var.S1, false);
                o76Var.f1();
                break;
            case 2:
                HashSet hashSet = o76Var.p2;
                p31 Y = p31.Y();
                if (Y != null) {
                    m00.v(hashSet.size() == 1 ? ue6.a0(null, null, 2131748889, pw2.p((TLRPC.User) hashSet.iterator().next())) : ue6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size())), Y, R.raw.voip_invite, 36);
                    break;
                }
                break;
            case 3:
                o51 o51Var = o76Var.J2;
                TLRPC.ChatFull N0 = fg7.s1(o76Var.a).N0(-o76Var.R1);
                o51Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                break;
            default:
                if (ae2.N(o76Var.Z0())) {
                    if (o76Var.v2.getParent() != null) {
                        ((ViewGroup) o76Var.v2.getParent()).removeView(o76Var.v2);
                    }
                    sb sbVar = o76Var.C2;
                    if (sbVar != null && sbVar.getParent() != null) {
                        ((ViewGroup) o76Var.C2.getParent()).removeView(o76Var.C2);
                    }
                    o76Var.j1.setPadding(0, 0, 0, 0);
                    break;
                }
                break;
        }
    }
}
