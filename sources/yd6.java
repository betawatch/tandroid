// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yd6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ae6 b;

    public /* synthetic */ yd6(ae6 ae6Var, byte b) {
        this.a = b;
        this.b = ae6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rj8 rj8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        ae6 ae6Var = this.b;
        switch (b) {
            case 0:
                rj8 rj8Var2 = ae6Var.a;
                if (rj8Var2 != null) {
                    rj8Var2.e();
                    break;
                }
                break;
            default:
                gib gibVar = ae6Var.c;
                if (gibVar != null && ae6Var.N() && (rj8Var = ae6Var.a) != null && rj8Var.c == 0 && (launchActivity = LaunchActivity.H1) != null && Settings.canDrawOverlays(launchActivity)) {
                    gibVar.S();
                    break;
                }
                break;
        }
    }
}
