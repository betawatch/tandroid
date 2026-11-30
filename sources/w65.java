// default package

import android.graphics.Typeface;
import android.provider.Settings;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w65 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ha5 b;

    public /* synthetic */ w65(ha5 ha5Var, byte b) {
        this.a = b;
        this.b = ha5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ha5 ha5Var = this.b;
        switch (b) {
            case 0:
                if (!ha5Var.j1()) {
                    LaunchActivity launchActivity = ha5Var.b2;
                    Typeface typeface = gl.a;
                    if (Settings.canDrawOverlays(launchActivity)) {
                        pb5.g0 = false;
                        break;
                    }
                }
                break;
            case 1:
                ha5Var.P0();
                break;
            case 2:
                if (ha5Var.T2 != null && ha5Var.K3 && VoIPService.getSharedInstance() != null) {
                    try {
                        ha5Var.v1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    ha5Var.I1(1, true);
                    gl.e3(ha5Var.p4, 80L);
                    ha5Var.K3 = false;
                    ha5Var.L3 = true;
                    break;
                }
                break;
            case 3:
                int i = ha5Var.M3;
                if (i == 1 || i == 2 || i == 6 || i == 5) {
                    ha5Var.M1(true, false);
                    break;
                }
            case 4:
                ha5Var.P0();
                ha5Var.M0();
                ha5Var.L0();
                ha5Var.y1.setTranslationY((-ha5Var.w3.d()) + ha5Var.b.getPaddingBottom());
                ha5Var.z1.invalidate();
                ha5Var.Q0();
                ha5Var.b.invalidate();
                break;
            case 5:
                ha5Var.dismiss();
                break;
            case 6:
                ha5Var.J1();
                gl.e3(ha5Var.x3, 1000L);
                break;
            case 7:
                i95 i95Var = ha5Var.k2;
                if (i95Var != null) {
                    i95Var.show();
                    break;
                }
                break;
            case 8:
                ha5Var.m5 = null;
                ha5Var.E1(true);
                break;
            case 9:
                ha5Var.q1();
                break;
            default:
                ce7.s1(ha5Var.n1.a).j0(null);
                break;
        }
    }
}
