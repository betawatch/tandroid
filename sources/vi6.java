// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zi6 b;

    public /* synthetic */ vi6(zi6 zi6Var, byte b) {
        this.a = b;
        this.b = zi6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        zi6 zi6Var = this.b;
        switch (b) {
            case 0:
                zi6Var.o();
                break;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                pj6 pj6Var = zi6Var.w;
                i = ((e) pj6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                pj6Var.presentFragment(premiumPreviewFragment);
                break;
            case 2:
                pj6 pj6Var2 = zi6Var.w;
                pj6Var2.a2(0, true, null, true);
                pj6Var2.P1(md6.M0(2131745599, null), md6.M0(2131751944, null));
                break;
            case 3:
                pj6 pj6Var3 = zi6Var.w;
                pj6Var3.a2(0, true, null, true);
                pj6Var3.P1(md6.M0(2131745599, null), md6.M0(2131751944, null));
                break;
            default:
                zi6Var.b.setLoading(false);
                break;
        }
    }
}
