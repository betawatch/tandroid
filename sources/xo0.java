// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ long c;

    public /* synthetic */ xo0(long j, zv1 zv1Var) {
        this.a = (byte) 7;
        this.c = j;
        this.b = zv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zv1 zv1Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                d41.b0(zv1Var).I(R.raw.stars_topup, nd6.M0(2131744717, null), hm.S2(nd6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                break;
            case 1:
                zv1Var.getMessagesController().f3(0, j, true);
                break;
            case 2:
                zv1Var.e6.put(j, 0);
                m4c m4cVar = zv1Var.g2;
                if (m4cVar != null) {
                    m4cVar.setAllTopicsHidden(false);
                }
                if (j == zv1Var.s4) {
                    zv1Var.D0.J(false);
                    break;
                }
                break;
            case 3:
                zv1 zv1Var2 = this.b;
                v31 v = d41.v(zv1Var2.getParentActivity(), zv1Var2, null, 1, this.c, 1, zv1Var2.getThemedColor(brb.wj), zv1Var2.getThemedColor(brb.yj), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
            case 4:
                zv1Var.presentFragment(zv1.ha(j));
                break;
            case 5:
                zv1Var.presentFragment(ProfileActivity.S2(j));
                break;
            case 6:
                zv1Var.h9(j);
                break;
            default:
                zv1Var.presentFragment(new ProfileActivity(ow6.k(j, "user_id"), null));
                break;
        }
    }

    public /* synthetic */ xo0(zv1 zv1Var, long j, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = j;
    }
}
