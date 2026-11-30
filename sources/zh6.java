// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ei6 b;

    public /* synthetic */ zh6(ei6 ei6Var, byte b) {
        this.a = b;
        this.b = ei6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        ei6 ei6Var = this.b;
        switch (b) {
            case 0:
                ei6Var.o();
                break;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                vi6 vi6Var = ei6Var.w;
                i = ((e) vi6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                vi6Var.presentFragment(premiumPreviewFragment);
                break;
            case 2:
                vi6 vi6Var2 = ei6Var.w;
                vi6Var2.I1(0, true, null, true);
                vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131751978, null));
                break;
            case 3:
                vi6 vi6Var3 = ei6Var.w;
                vi6Var3.I1(0, true, null, true);
                vi6Var3.y1(sc6.M0(2131745790, null), sc6.M0(2131751978, null));
                break;
            default:
                ei6Var.b.setLoading(false);
                break;
        }
    }
}
