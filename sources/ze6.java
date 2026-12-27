// default package

import android.view.Window;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ze6 {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public boolean c;
    public final Object d;

    public ze6(LaunchActivity launchActivity, boolean z) {
        this.d = new WeakReference(launchActivity);
    }

    public final void a() {
        switch (this.a) {
            case 0:
                b(false);
                this.c = true;
                break;
            default:
                b(false);
                this.c = true;
                break;
        }
    }

    public final void b(boolean z) {
        int i;
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                if (this.b != z && !this.c) {
                    this.b = z;
                    LaunchActivity launchActivity = (LaunchActivity) ((WeakReference) obj).get();
                    if (launchActivity != null) {
                        String str = LaunchActivity.I1;
                        int i2 = launchActivity.H1 + (z ? 1 : -1);
                        launchActivity.H1 = i2;
                        ye6 ye6Var = launchActivity.y0;
                        if (ye6Var != null) {
                            ye6Var.setVisibility(i2 <= 0 ? 0 : 8);
                        }
                        launchActivity.getWindow();
                        break;
                    }
                }
                break;
            default:
                if (this.b != z && !this.c) {
                    this.b = z;
                    rge rgeVar = (rge) obj;
                    if (z) {
                        i = rgeVar.b + 1;
                        rgeVar.b = i;
                    } else {
                        i = rgeVar.b - 1;
                        rgeVar.b = i;
                    }
                    boolean z2 = i > 0;
                    if (rgeVar.a != z2) {
                        rgeVar.a = z2;
                        Window window = (Window) ((WeakReference) ((eye) rgeVar.c).b).get();
                        if (window != null) {
                            window.getDecorView().setVisibility(z2 ? 8 : 0);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public ze6(rge rgeVar) {
        this.d = rgeVar;
    }
}
