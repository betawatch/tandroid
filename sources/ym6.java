// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ym6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an6 b;

    public /* synthetic */ ym6(an6 an6Var, byte b) {
        this.a = b;
        this.b = an6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hu8 hu8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        an6 an6Var = this.b;
        switch (b) {
            case 0:
                hu8 hu8Var2 = an6Var.a;
                if (hu8Var2 != null) {
                    hu8Var2.e();
                    break;
                }
                break;
            default:
                gvb gvbVar = an6Var.c;
                if (gvbVar != null && an6Var.L() && (hu8Var = an6Var.a) != null && hu8Var.c == 0 && (launchActivity = LaunchActivity.N1) != null && Settings.canDrawOverlays(launchActivity)) {
                    gvbVar.S();
                    break;
                }
                break;
        }
    }
}
