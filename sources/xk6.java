// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl6 b;

    public /* synthetic */ xk6(bl6 bl6Var, byte b) {
        this.a = b;
        this.b = bl6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        bl6 bl6Var = this.b;
        switch (b) {
            case 0:
                bl6Var.o();
                break;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                tl6 tl6Var = bl6Var.w;
                i = ((e) tl6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                tl6Var.presentFragment(premiumPreviewFragment);
                break;
            case 2:
                tl6 tl6Var2 = bl6Var.w;
                tl6Var2.J1(0, true, null, true);
                tl6Var2.z1(qf6.M0(2131745782, null), qf6.M0(2131751978, null));
                break;
            case 3:
                tl6 tl6Var3 = bl6Var.w;
                tl6Var3.J1(0, true, null, true);
                tl6Var3.z1(qf6.M0(2131745782, null), qf6.M0(2131751978, null));
                break;
            default:
                bl6Var.b.setLoading(false);
                break;
        }
    }
}
