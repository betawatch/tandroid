// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class zd6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ be6 b;

    public /* synthetic */ zd6(be6 be6Var, byte b) {
        this.a = b;
        this.b = be6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sj8 sj8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        be6 be6Var = this.b;
        switch (b) {
            case 0:
                sj8 sj8Var2 = be6Var.a;
                if (sj8Var2 != null) {
                    sj8Var2.e();
                    break;
                }
                break;
            default:
                hib hibVar = be6Var.c;
                if (hibVar != null && be6Var.N() && (sj8Var = be6Var.a) != null && sj8Var.c == 0 && (launchActivity = LaunchActivity.H1) != null && Settings.canDrawOverlays(launchActivity)) {
                    hibVar.S();
                    break;
                }
                break;
        }
    }
}
