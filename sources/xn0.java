// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xn0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;
    public final /* synthetic */ long c;

    public /* synthetic */ xn0(long j, cv1 cv1Var) {
        this.a = (byte) 7;
        this.c = j;
        this.b = cv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cv1 cv1Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                e31.b0(cv1Var).I(R.raw.stars_topup, xd6.M0(2131744741, null), hl.T2(xd6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                break;
            case 1:
                cv1Var.getMessagesController().e3(0, j, true);
                break;
            case 2:
                cv1Var.e6.put(j, 0);
                j5c j5cVar = cv1Var.g2;
                if (j5cVar != null) {
                    j5cVar.setAllTopicsHidden(false);
                }
                if (j == cv1Var.s4) {
                    cv1Var.D0.J(false);
                    break;
                }
                break;
            case 3:
                cv1 cv1Var2 = this.b;
                w21 v = e31.v(cv1Var2.getParentActivity(), cv1Var2, null, 1, this.c, 1, cv1Var2.getThemedColor(xrb.wj), cv1Var2.getThemedColor(xrb.yj), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
            case 4:
                cv1Var.presentFragment(cv1.fa(j));
                break;
            case 5:
                cv1Var.presentFragment(ProfileActivity.P2(j));
                break;
            case 6:
                cv1Var.f9(j);
                break;
            default:
                cv1Var.presentFragment(new ProfileActivity(uv6.k(j, "user_id"), null));
                break;
        }
    }

    public /* synthetic */ xn0(cv1 cv1Var, long j, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = j;
    }
}
