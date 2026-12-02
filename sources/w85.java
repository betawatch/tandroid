// default package

import android.graphics.Typeface;
import android.provider.Settings;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jc5 b;

    public /* synthetic */ w85(jc5 jc5Var, byte b) {
        this.a = b;
        this.b = jc5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jc5 jc5Var = this.b;
        switch (b) {
            case 0:
                if (!jc5Var.d1()) {
                    LaunchActivity launchActivity = jc5Var.X1;
                    Typeface typeface = gl.a;
                    if (Settings.canDrawOverlays(launchActivity)) {
                        rd5.g0 = false;
                        break;
                    }
                }
                break;
            case 1:
                jc5Var.J0();
                break;
            case 2:
                if (jc5Var.P2 != null && jc5Var.G3 && VoIPService.getSharedInstance() != null) {
                    try {
                        jc5Var.r1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    jc5Var.C1(1, true);
                    gl.e3(jc5Var.l4, 80L);
                    jc5Var.G3 = false;
                    jc5Var.H3 = true;
                    break;
                }
                break;
            case 3:
                int i = jc5Var.I3;
                if (i == 1 || i == 2 || i == 6 || i == 5) {
                    jc5Var.G1(true, false);
                    break;
                }
            case 4:
                jc5Var.J0();
                jc5Var.G0();
                jc5Var.F0();
                jc5Var.u1.setTranslationY((-jc5Var.s3.d()) + jc5Var.b.getPaddingBottom());
                jc5Var.v1.invalidate();
                jc5Var.K0();
                jc5Var.b.invalidate();
                break;
            case 5:
                jc5Var.dismiss();
                break;
            case 6:
                jc5Var.D1();
                gl.e3(jc5Var.t3, 1000L);
                break;
            case 7:
                jb5 jb5Var = jc5Var.g2;
                if (jb5Var != null) {
                    jb5Var.show();
                    break;
                }
                break;
            case 8:
                jc5Var.i5 = null;
                jc5Var.y1(true);
                break;
            case 9:
                jc5Var.k1();
                break;
            default:
                fg7.s1(jc5Var.j1.a).j0(null);
                break;
        }
    }
}
