// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ky0 b;

    public /* synthetic */ xx0(ky0 ky0Var, byte b) {
        this.a = b;
        this.b = ky0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ky0 ky0Var = this.b;
        switch (b) {
            case 0:
                by0 by0Var = ky0Var.c;
                ol.C2(by0Var);
                ky0Var.f1.getLayoutContainer().addView(by0Var);
                break;
            case 1:
                ky0Var.dismiss();
                break;
            case 2:
                try {
                    ky0Var.E();
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 3:
                ky0Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new PremiumPreviewFragment(0, "create_bot"));
                    break;
                }
                break;
            case 4:
                ky0Var.dismiss();
                es7.f(ygc.t0).k(es7.U2, new Object[0]);
                ol.e3(new rk6((byte) 18), 220L);
                break;
            default:
                ky0Var.b0 = true;
                ky0Var.c0 = true;
                break;
        }
    }
}
