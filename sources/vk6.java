// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk6 b;

    public /* synthetic */ vk6(zk6 zk6Var, byte b) {
        this.a = b;
        this.b = zk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        zk6 zk6Var = this.b;
        switch (b) {
            case 0:
                zk6Var.o();
                break;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                rl6 rl6Var = zk6Var.w;
                i = ((e) rl6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                rl6Var.presentFragment(premiumPreviewFragment);
                break;
            case 2:
                rl6 rl6Var2 = zk6Var.w;
                rl6Var2.J1(0, true, null, true);
                rl6Var2.z1(of6.M0(2131745785, null), of6.M0(2131751978, null));
                break;
            case 3:
                rl6 rl6Var3 = zk6Var.w;
                rl6Var3.J1(0, true, null, true);
                rl6Var3.z1(of6.M0(2131745785, null), of6.M0(2131751978, null));
                break;
            default:
                zk6Var.b.setLoading(false);
                break;
        }
    }
}
