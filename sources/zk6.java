// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dl6 b;

    public /* synthetic */ zk6(dl6 dl6Var, byte b) {
        this.a = b;
        this.b = dl6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        dl6 dl6Var = this.b;
        switch (b) {
            case 0:
                dl6Var.o();
                break;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                tl6 tl6Var = dl6Var.w;
                i = ((e) tl6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                tl6Var.presentFragment(premiumPreviewFragment);
                break;
            case 2:
                tl6 tl6Var2 = dl6Var.w;
                tl6Var2.a2(0, true, null, true);
                tl6Var2.P1(rf6.M0(2131745599, null), rf6.M0(2131751944, null));
                break;
            case 3:
                tl6 tl6Var3 = dl6Var.w;
                tl6Var3.a2(0, true, null, true);
                tl6Var3.P1(rf6.M0(2131745599, null), rf6.M0(2131751944, null));
                break;
            default:
                dl6Var.b.setLoading(false);
                break;
        }
    }
}
