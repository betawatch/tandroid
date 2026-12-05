// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ly0 b;

    public /* synthetic */ yx0(ly0 ly0Var, byte b) {
        this.a = b;
        this.b = ly0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ly0 ly0Var = this.b;
        switch (b) {
            case 0:
                cy0 cy0Var = ly0Var.c;
                pl.D2(cy0Var);
                ly0Var.f1.getLayoutContainer().addView(cy0Var);
                break;
            case 1:
                ly0Var.dismiss();
                break;
            case 2:
                try {
                    ly0Var.E();
                    break;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 3:
                ly0Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new PremiumPreviewFragment(0, "create_bot"));
                    break;
                }
                break;
            case 4:
                ly0Var.dismiss();
                rt7.f(nic.t0).k(rt7.W2, new Object[0]);
                pl.f3(new cl6((byte) 18), 220L);
                break;
            default:
                ly0Var.b0 = true;
                ly0Var.c0 = true;
                break;
        }
    }
}
