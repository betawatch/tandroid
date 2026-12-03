// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mv1 b;

    public /* synthetic */ vu1(mv1 mv1Var, byte b) {
        this.a = b;
        this.b = mv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mv1 mv1Var = this.b;
        switch (b) {
            case 0:
                cw1 cw1Var = mv1Var.a;
                cw1Var.v5 = null;
                cw1Var.w5 = null;
                break;
            case 1:
                cw1 cw1Var2 = mv1Var.a;
                new dq8((e) cw1Var2, 8, true).show();
                cw1Var2.getMessagesController().P3();
                break;
            case 2:
                cw1 cw1Var3 = mv1Var.a;
                new dq8((e) cw1Var3, 8, true).show();
                cw1Var3.getMessagesController().P3();
                break;
            case 3:
                cw1 cw1Var4 = mv1Var.a;
                new dq8((e) cw1Var4, 8, true).show();
                cw1Var4.getMessagesController().P3();
                break;
            case 4:
                mv1Var.a.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                break;
            case 5:
                cw1 cw1Var5 = mv1Var.a;
                cw1Var5.v5 = null;
                cw1Var5.w5 = null;
                break;
            case 6:
                mv1Var.a.a0.n1();
                break;
            case 7:
                mv1Var.a.a0.n1();
                break;
            case 8:
                cw1 cw1Var6 = mv1Var.a;
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.V0 = true;
                cw1Var6.presentFragment(themeActivity);
                break;
            default:
                cw1 cw1Var7 = mv1Var.a;
                cw1Var7.showDialog(new dq8((e) cw1Var7, 39, false));
                break;
        }
    }
}
