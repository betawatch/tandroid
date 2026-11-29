// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bj6 b;

    public /* synthetic */ wi6(bj6 bj6Var, byte b) {
        this.a = b;
        this.b = bj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        bj6 bj6Var = this.b;
        switch (b) {
            case 0:
                bj6Var.o();
                break;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                rj6 rj6Var = bj6Var.w;
                i = ((e) rj6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                rj6Var.presentFragment(premiumPreviewFragment);
                break;
            case 2:
                rj6 rj6Var2 = bj6Var.w;
                rj6Var2.J1(0, true, null, true);
                rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131751954, null));
                break;
            case 3:
                rj6 rj6Var3 = bj6Var.w;
                rj6Var3.J1(0, true, null, true);
                rj6Var3.z1(nd6.M0(2131745766, null), nd6.M0(2131751954, null));
                break;
            default:
                bj6Var.b.setLoading(false);
                break;
        }
    }
}
