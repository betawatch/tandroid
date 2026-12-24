// default package

import android.graphics.Typeface;
import android.provider.Settings;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wc5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jg5 b;

    public /* synthetic */ wc5(jg5 jg5Var, byte b) {
        this.a = b;
        this.b = jg5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jg5 jg5Var = this.b;
        switch (b) {
            case 0:
                if (!jg5Var.e1()) {
                    LaunchActivity launchActivity = jg5Var.X1;
                    Typeface typeface = bm.a;
                    if (Settings.canDrawOverlays(launchActivity)) {
                        qh5.g0 = false;
                        break;
                    }
                }
                break;
            case 1:
                jg5Var.K0();
                break;
            case 2:
                if (jg5Var.P2 != null && jg5Var.G3 && VoIPService.getSharedInstance() != null) {
                    try {
                        jg5Var.r1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    jg5Var.D1(1, true);
                    bm.h3(jg5Var.l4, 80L);
                    jg5Var.G3 = false;
                    jg5Var.H3 = true;
                    break;
                }
                break;
            case 3:
                int i = jg5Var.I3;
                if (i == 1 || i == 2 || i == 6 || i == 5) {
                    jg5Var.H1(true, false);
                    break;
                }
            case 4:
                jg5Var.K0();
                jg5Var.H0();
                jg5Var.G0();
                jg5Var.u1.setTranslationY((-jg5Var.s3.d()) + jg5Var.b.getPaddingBottom());
                jg5Var.v1.invalidate();
                jg5Var.L0();
                jg5Var.b.invalidate();
                break;
            case 5:
                jg5Var.dismiss();
                break;
            case 6:
                jg5Var.E1();
                bm.h3(jg5Var.t3, 1000L);
                break;
            case 7:
                jf5 jf5Var = jg5Var.g2;
                if (jf5Var != null) {
                    jf5Var.show();
                    break;
                }
                break;
            case 8:
                jg5Var.i5 = null;
                jg5Var.z1(true);
                break;
            case 9:
                jg5Var.l1();
                break;
            default:
                pk7.u1(jg5Var.j1.a).j0(null);
                break;
        }
    }
}
