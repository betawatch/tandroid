// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dt6 b;

    public /* synthetic */ zs6(dt6 dt6Var, byte b) {
        this.a = b;
        this.b = dt6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        dt6 dt6Var = this.b;
        switch (b) {
            case 0:
                dt6Var.o();
                break;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                ut6 ut6Var = dt6Var.w;
                i = ((e) ut6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                ut6Var.presentFragment(premiumPreviewFragment);
                break;
            case 2:
                ut6 ut6Var2 = dt6Var.w;
                ut6Var2.S1(0, true, null, true);
                ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131751980, null));
                break;
            case 3:
                ut6 ut6Var3 = dt6Var.w;
                ut6Var3.S1(0, true, null, true);
                ut6Var3.H1(on6.M0(2131745674, null), on6.M0(2131751980, null));
                break;
            default:
                dt6Var.b.setLoading(false);
                break;
        }
    }
}
