// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                e31.b0(cv1Var).I(R.raw.stars_topup, sc6.M0(2131744741, null), gl.T2(sc6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                break;
            case 1:
                cv1Var.getMessagesController().e3(0, j, true);
                break;
            case 2:
                cv1Var.e6.put(j, 0);
                c4c c4cVar = cv1Var.g2;
                if (c4cVar != null) {
                    c4cVar.setAllTopicsHidden(false);
                }
                if (j == cv1Var.s4) {
                    cv1Var.D0.J(false);
                    break;
                }
                break;
            case 3:
                cv1 cv1Var2 = this.b;
                w21 v = e31.v(cv1Var2.getParentActivity(), cv1Var2, null, 1, this.c, 1, cv1Var2.getThemedColor(pqb.wj), cv1Var2.getThemedColor(pqb.yj), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
            case 4:
                cv1Var.presentFragment(cv1.ga(j));
                break;
            case 5:
                cv1Var.presentFragment(ProfileActivity.P2(j));
                break;
            case 6:
                cv1Var.g9(j);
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
