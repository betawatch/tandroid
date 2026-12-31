// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iu1 b;

    public /* synthetic */ xt1(iu1 iu1Var, byte b) {
        this.a = b;
        this.b = iu1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iu1 iu1Var = this.b;
        switch (b) {
            case 0:
                wu1 wu1Var = iu1Var.a;
                new gq8((e) wu1Var, 8, true).show();
                wu1Var.getMessagesController().T3();
                break;
            case 1:
                wu1 wu1Var2 = iu1Var.a;
                new gq8((e) wu1Var2, 8, true).show();
                wu1Var2.getMessagesController().T3();
                break;
            case 2:
                wu1 wu1Var3 = iu1Var.a;
                new gq8((e) wu1Var3, 8, true).show();
                wu1Var3.getMessagesController().T3();
                break;
            case 3:
                iu1Var.a.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                break;
            case 4:
                wu1 wu1Var4 = iu1Var.a;
                wu1Var4.showDialog(new gq8((e) wu1Var4, 39, false));
                break;
            case 5:
                wu1 wu1Var5 = iu1Var.a;
                wu1Var5.A5 = null;
                wu1Var5.B5 = null;
                break;
            case 6:
                wu1 wu1Var6 = iu1Var.a;
                wu1Var6.A5 = null;
                wu1Var6.B5 = null;
                break;
            case 7:
                iu1Var.a.e0.v1();
                break;
            case 8:
                iu1Var.a.e0.v1();
                break;
            default:
                wu1 wu1Var7 = iu1Var.a;
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.b1 = true;
                wu1Var7.presentFragment(themeActivity);
                break;
        }
    }
}
