// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ long c;

    public /* synthetic */ vp0(long j, yv1 yv1Var) {
        this.a = (byte) 7;
        this.c = j;
        this.b = yv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yv1 yv1Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                v41.b0(yv1Var).I(R.raw.stars_topup, fj6.M0(2131744512, null), nm.X2(fj6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                break;
            case 1:
                yv1Var.getMessagesController().h3(0, j, true);
                break;
            case 2:
                yv1Var.j6.put(j, 0);
                rze rzeVar = yv1Var.k2;
                if (rzeVar != null) {
                    rzeVar.setAllTopicsHidden(false);
                }
                if (j == yv1Var.w4) {
                    yv1Var.H0.J(false);
                    break;
                }
                break;
            case 3:
                yv1 yv1Var2 = this.b;
                o41 v = v41.v(yv1Var2.getParentActivity(), yv1Var2, null, 1, this.c, 1, yv1Var2.getThemedColor(yle.oj), yv1Var2.getThemedColor(yle.qj), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
            case 4:
                yv1Var.presentFragment(yv1.ra(j));
                break;
            case 5:
                yv1Var.presentFragment(ProfileActivity.m3(j));
                break;
            case 6:
                yv1Var.r9(j);
                break;
            default:
                yv1Var.presentFragment(new ProfileActivity(zt6.k(j, "user_id"), null));
                break;
        }
    }

    public /* synthetic */ vp0(yv1 yv1Var, long j, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = j;
    }
}
