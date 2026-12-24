// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wq0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx1 b;
    public final /* synthetic */ long c;

    public /* synthetic */ wq0(long j, yx1 yx1Var) {
        this.a = (byte) 7;
        this.c = j;
        this.b = yx1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yx1 yx1Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                d61.b0(yx1Var).I(R.raw.stars_topup, xo6.M0(2131744542, null), cn.W2(xo6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                break;
            case 1:
                yx1Var.getMessagesController().i3(0, j, true);
                break;
            case 2:
                yx1Var.i6.put(j, 0);
                imc imcVar = yx1Var.k2;
                if (imcVar != null) {
                    imcVar.setAllTopicsHidden(false);
                }
                if (j == yx1Var.w4) {
                    yx1Var.H0.J(false);
                    break;
                }
                break;
            case 3:
                yx1 yx1Var2 = this.b;
                w51 v = d61.v(yx1Var2.getParentActivity(), yx1Var2, null, 1, this.c, 1, yx1Var2.getThemedColor(l8c.oj), yx1Var2.getThemedColor(l8c.qj), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
            case 4:
                yx1Var.presentFragment(yx1.na(j));
                break;
            case 5:
                yx1Var.presentFragment(ProfileActivity.m3(j));
                break;
            case 6:
                yx1Var.n9(j);
                break;
            default:
                yx1Var.presentFragment(new ProfileActivity(yz6.i(j, "user_id"), null));
                break;
        }
    }

    public /* synthetic */ wq0(yx1 yx1Var, long j, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = j;
    }
}
