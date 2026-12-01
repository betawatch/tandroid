// default package

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p76 b;

    public /* synthetic */ z66(p76 p76Var, byte b) {
        this.a = b;
        this.b = p76Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p76 p76Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    lg0 lg0Var = new lg0();
                    lg0Var.a = true;
                    p76Var.B2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), lg0Var);
                    break;
                }
                break;
            case 1:
                p76Var.o2.h(p76Var.S1, false);
                p76Var.f1();
                break;
            case 2:
                HashSet hashSet = p76Var.p2;
                p31 Y = p31.Y();
                if (Y != null) {
                    m00.v(hashSet.size() == 1 ? ve6.a0(null, null, 2131748889, pw2.p((TLRPC.User) hashSet.iterator().next())) : ve6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size())), Y, R.raw.voip_invite, 36);
                    break;
                }
                break;
            case 3:
                o51 o51Var = p76Var.J2;
                TLRPC.ChatFull N0 = fg7.s1(p76Var.a).N0(-p76Var.R1);
                o51Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                break;
            default:
                if (ae2.N(p76Var.Z0())) {
                    if (p76Var.v2.getParent() != null) {
                        ((ViewGroup) p76Var.v2.getParent()).removeView(p76Var.v2);
                    }
                    sb sbVar = p76Var.C2;
                    if (sbVar != null && sbVar.getParent() != null) {
                        ((ViewGroup) p76Var.C2.getParent()).removeView(p76Var.C2);
                    }
                    p76Var.j1.setPadding(0, 0, 0, 0);
                    break;
                }
                break;
        }
    }
}
