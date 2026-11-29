// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ my0 b;

    public /* synthetic */ zx0(my0 my0Var, byte b) {
        this.a = b;
        this.b = my0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        my0 my0Var = this.b;
        switch (b) {
            case 0:
                dy0 dy0Var = my0Var.c;
                hm.B2(dy0Var);
                my0Var.i1.getLayoutContainer().addView(dy0Var);
                break;
            case 1:
                my0Var.dismiss();
                break;
            case 2:
                try {
                    my0Var.H();
                    break;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 3:
                my0Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new PremiumPreviewFragment(0, "create_bot"));
                    break;
                }
                break;
            case 4:
                my0Var.dismiss();
                op7.f(aec.t0).k(op7.U2, new Object[0]);
                hm.d3(new qi6((byte) 18), 220L);
                break;
            default:
                my0Var.c0 = true;
                my0Var.d0 = true;
                break;
        }
    }
}
