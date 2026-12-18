// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw1 b;
    public final /* synthetic */ long c;

    public /* synthetic */ wp0(long j, zw1 zw1Var) {
        this.a = (byte) 7;
        this.c = j;
        this.b = zw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zw1 zw1Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                d51.b0(zw1Var).I(R.raw.stars_topup, on6.M0(2131744616, null), cm.V2(on6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                break;
            case 1:
                zw1Var.getMessagesController().e3(0, j, true);
                break;
            case 2:
                zw1Var.h6.put(j, 0);
                ekc ekcVar = zw1Var.j2;
                if (ekcVar != null) {
                    ekcVar.setAllTopicsHidden(false);
                }
                if (j == zw1Var.v4) {
                    zw1Var.G0.J(false);
                    break;
                }
                break;
            case 3:
                zw1 zw1Var2 = this.b;
                w41 v = d51.v(zw1Var2.getParentActivity(), zw1Var2, null, 1, this.c, 1, zw1Var2.getThemedColor(j6c.oj), zw1Var2.getThemedColor(j6c.qj), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
            case 4:
                zw1Var.presentFragment(zw1.ka(j));
                break;
            case 5:
                zw1Var.presentFragment(ProfileActivity.i3(j));
                break;
            case 6:
                zw1Var.k9(j);
                break;
            default:
                zw1Var.presentFragment(new ProfileActivity(ny6.i(j, "user_id"), null));
                break;
        }
    }

    public /* synthetic */ wp0(zw1 zw1Var, long j, byte b) {
        this.a = b;
        this.b = zw1Var;
        this.c = j;
    }
}
