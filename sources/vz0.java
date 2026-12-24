// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vz0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i01 b;

    public /* synthetic */ vz0(i01 i01Var, byte b) {
        this.a = b;
        this.b = i01Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i01 i01Var = this.b;
        switch (b) {
            case 0:
                zz0 zz0Var = i01Var.c;
                cn.F2(zz0Var);
                i01Var.i1.getLayoutContainer().addView(zz0Var);
                break;
            case 1:
                i01Var.dismiss();
                break;
            case 2:
                try {
                    i01Var.D();
                    break;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 3:
                i01Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new PremiumPreviewFragment(0, "create_bot"));
                    break;
                }
                break;
            case 4:
                i01Var.dismiss();
                j38.f(hwc.w0).k(j38.W2, new Object[0]);
                cn.h3(new hz6((byte) 17), 220L);
                break;
            default:
                i01Var.e0 = true;
                i01Var.f0 = true;
                break;
        }
    }
}
