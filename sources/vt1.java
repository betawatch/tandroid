// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mu1 b;

    public /* synthetic */ vt1(mu1 mu1Var, byte b) {
        this.a = b;
        this.b = mu1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mu1 mu1Var = this.b;
        switch (b) {
            case 0:
                cv1 cv1Var = mu1Var.a;
                cv1Var.v5 = null;
                cv1Var.w5 = null;
                break;
            case 1:
                cv1 cv1Var2 = mu1Var.a;
                new an8((e) cv1Var2, 8, true).show();
                cv1Var2.getMessagesController().O3();
                break;
            case 2:
                cv1 cv1Var3 = mu1Var.a;
                new an8((e) cv1Var3, 8, true).show();
                cv1Var3.getMessagesController().O3();
                break;
            case 3:
                cv1 cv1Var4 = mu1Var.a;
                new an8((e) cv1Var4, 8, true).show();
                cv1Var4.getMessagesController().O3();
                break;
            case 4:
                mu1Var.a.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                break;
            case 5:
                cv1 cv1Var5 = mu1Var.a;
                cv1Var5.v5 = null;
                cv1Var5.w5 = null;
                break;
            case 6:
                mu1Var.a.a0.o1();
                break;
            case 7:
                mu1Var.a.a0.o1();
                break;
            case 8:
                cv1 cv1Var6 = mu1Var.a;
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.V0 = true;
                cv1Var6.presentFragment(themeActivity);
                break;
            default:
                cv1 cv1Var7 = mu1Var.a;
                cv1Var7.showDialog(new an8((e) cv1Var7, 39, false));
                break;
        }
    }
}
