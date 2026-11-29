// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yb6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ac6 b;

    public /* synthetic */ yb6(ac6 ac6Var, byte b) {
        this.a = b;
        this.b = ac6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xg8 xg8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        ac6 ac6Var = this.b;
        switch (b) {
            case 0:
                xg8 xg8Var2 = ac6Var.a;
                if (xg8Var2 != null) {
                    xg8Var2.e();
                    break;
                }
                break;
            default:
                lfb lfbVar = ac6Var.c;
                if (lfbVar != null && ac6Var.P() && (xg8Var = ac6Var.a) != null && xg8Var.c == 0 && (launchActivity = LaunchActivity.H1) != null && Settings.canDrawOverlays(launchActivity)) {
                    lfbVar.S();
                    break;
                }
                break;
        }
    }
}
