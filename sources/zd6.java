// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
