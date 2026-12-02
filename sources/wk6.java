// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ al6 b;

    public /* synthetic */ wk6(al6 al6Var, byte b) {
        this.a = b;
        this.b = al6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        al6 al6Var = this.b;
        switch (b) {
            case 0:
                al6Var.o();
                break;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                sl6 sl6Var = al6Var.w;
                i = ((e) sl6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                sl6Var.presentFragment(premiumPreviewFragment);
                break;
            case 2:
                sl6 sl6Var2 = al6Var.w;
                sl6Var2.J1(0, true, null, true);
                sl6Var2.z1(pf6.M0(2131745785, null), pf6.M0(2131751978, null));
                break;
            case 3:
                sl6 sl6Var3 = al6Var.w;
                sl6Var3.J1(0, true, null, true);
                sl6Var3.z1(pf6.M0(2131745785, null), pf6.M0(2131751978, null));
                break;
            default:
                al6Var.b.setLoading(false);
                break;
        }
    }
}
