// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kv1 b;

    public /* synthetic */ vu1(kv1 kv1Var, byte b) {
        this.a = b;
        this.b = kv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kv1 kv1Var = this.b;
        switch (b) {
            case 0:
                yv1 yv1Var = kv1Var.a;
                yv1Var.A5 = null;
                yv1Var.B5 = null;
                break;
            case 1:
                yv1 yv1Var2 = kv1Var.a;
                new dv8((e) yv1Var2, 8, true).show();
                yv1Var2.getMessagesController().T3();
                break;
            case 2:
                yv1 yv1Var3 = kv1Var.a;
                new dv8((e) yv1Var3, 8, true).show();
                yv1Var3.getMessagesController().T3();
                break;
            case 3:
                yv1 yv1Var4 = kv1Var.a;
                new dv8((e) yv1Var4, 8, true).show();
                yv1Var4.getMessagesController().T3();
                break;
            case 4:
                kv1Var.a.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                break;
            case 5:
                yv1 yv1Var5 = kv1Var.a;
                yv1Var5.showDialog(new dv8((e) yv1Var5, 39, false));
                break;
            case 6:
                yv1 yv1Var6 = kv1Var.a;
                yv1Var6.A5 = null;
                yv1Var6.B5 = null;
                break;
            case 7:
                kv1Var.a.e0.u1();
                break;
            case 8:
                kv1Var.a.e0.u1();
                break;
            default:
                yv1 yv1Var7 = kv1Var.a;
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.b1 = true;
                yv1Var7.presentFragment(themeActivity);
                break;
        }
    }
}
