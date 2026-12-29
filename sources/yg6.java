// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class yg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah6 b;

    public /* synthetic */ yg6(ah6 ah6Var, byte b) {
        this.a = b;
        this.b = ah6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        po8 po8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        ah6 ah6Var = this.b;
        switch (b) {
            case 0:
                po8 po8Var2 = ah6Var.a;
                if (po8Var2 != null) {
                    po8Var2.e();
                    break;
                }
                break;
            default:
                lmb lmbVar = ah6Var.c;
                if (lmbVar != null && ah6Var.H() && (po8Var = ah6Var.a) != null && po8Var.c == 0 && (launchActivity = LaunchActivity.N1) != null && Settings.canDrawOverlays(launchActivity)) {
                    lmbVar.S();
                    break;
                }
                break;
        }
    }
}
