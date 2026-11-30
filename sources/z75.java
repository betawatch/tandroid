// default package

import android.graphics.Typeface;
import android.provider.Settings;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lb5 b;

    public /* synthetic */ z75(lb5 lb5Var, byte b) {
        this.a = b;
        this.b = lb5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lb5 lb5Var = this.b;
        switch (b) {
            case 0:
                if (!lb5Var.j1()) {
                    LaunchActivity launchActivity = lb5Var.b2;
                    Typeface typeface = hl.a;
                    if (Settings.canDrawOverlays(launchActivity)) {
                        tc5.g0 = false;
                        break;
                    }
                }
                break;
            case 1:
                lb5Var.P0();
                break;
            case 2:
                if (lb5Var.T2 != null && lb5Var.K3 && VoIPService.getSharedInstance() != null) {
                    try {
                        lb5Var.v1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    lb5Var.I1(1, true);
                    hl.e3(lb5Var.p4, 80L);
                    lb5Var.K3 = false;
                    lb5Var.L3 = true;
                    break;
                }
                break;
            case 3:
                int i = lb5Var.M3;
                if (i == 1 || i == 2 || i == 6 || i == 5) {
                    lb5Var.M1(true, false);
                    break;
                }
            case 4:
                lb5Var.P0();
                lb5Var.M0();
                lb5Var.L0();
                lb5Var.y1.setTranslationY((-lb5Var.w3.d()) + lb5Var.b.getPaddingBottom());
                lb5Var.z1.invalidate();
                lb5Var.Q0();
                lb5Var.b.invalidate();
                break;
            case 5:
                lb5Var.dismiss();
                break;
            case 6:
                lb5Var.J1();
                hl.e3(lb5Var.x3, 1000L);
                break;
            case 7:
                ma5 ma5Var = lb5Var.k2;
                if (ma5Var != null) {
                    ma5Var.show();
                    break;
                }
                break;
            case 8:
                lb5Var.m5 = null;
                lb5Var.E1(true);
                break;
            case 9:
                lb5Var.q1();
                break;
            default:
                ef7.s1(lb5Var.n1.a).j0(null);
                break;
        }
    }
}
