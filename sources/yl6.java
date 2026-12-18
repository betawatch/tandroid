// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yl6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am6 b;

    public /* synthetic */ yl6(am6 am6Var, byte b) {
        this.a = b;
        this.b = am6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zt8 zt8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        am6 am6Var = this.b;
        switch (b) {
            case 0:
                zt8 zt8Var2 = am6Var.a;
                if (zt8Var2 != null) {
                    zt8Var2.e();
                    break;
                }
                break;
            default:
                kub kubVar = am6Var.c;
                if (kubVar != null && am6Var.M() && (zt8Var = am6Var.a) != null && zt8Var.c == 0 && (launchActivity = LaunchActivity.L1) != null && Settings.canDrawOverlays(launchActivity)) {
                    kubVar.S();
                    break;
                }
                break;
        }
    }
}
