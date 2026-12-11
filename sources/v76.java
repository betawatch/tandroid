// default package

import android.view.Window;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class v76 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public boolean c;
    public final Object d;

    public v76(LaunchActivity launchActivity, boolean z) {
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
                        String str = LaunchActivity.D1;
                        int i2 = launchActivity.C1 + (z ? 1 : -1);
                        launchActivity.C1 = i2;
                        u76 u76Var = launchActivity.v0;
                        if (u76Var != null) {
                            u76Var.setVisibility(i2 <= 0 ? 0 : 8);
                        }
                        launchActivity.getWindow();
                        break;
                    }
                }
                break;
            default:
                if (this.b != z && !this.c) {
                    this.b = z;
                    klc klcVar = (klc) obj;
                    if (z) {
                        i = klcVar.b + 1;
                        klcVar.b = i;
                    } else {
                        i = klcVar.b - 1;
                        klcVar.b = i;
                    }
                    boolean z2 = i > 0;
                    if (klcVar.a != z2) {
                        klcVar.a = z2;
                        Window window = (Window) ((WeakReference) ((cyb) klcVar.c).b).get();
                        if (window != null) {
                            window.getDecorView().setVisibility(z2 ? 8 : 0);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public v76(klc klcVar) {
        this.d = klcVar;
    }
}
