// default package

import android.view.Window;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class w86 {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public boolean c;
    public final Object d;

    public w86(LaunchActivity launchActivity, boolean z) {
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
                        v86 v86Var = launchActivity.v0;
                        if (v86Var != null) {
                            v86Var.setVisibility(i2 <= 0 ? 0 : 8);
                        }
                        launchActivity.getWindow();
                        break;
                    }
                }
                break;
            default:
                if (this.b != z && !this.c) {
                    this.b = z;
                    pnc pncVar = (pnc) obj;
                    if (z) {
                        i = pncVar.b + 1;
                        pncVar.b = i;
                    } else {
                        i = pncVar.b - 1;
                        pncVar.b = i;
                    }
                    boolean z2 = i > 0;
                    if (pncVar.a != z2) {
                        pncVar.a = z2;
                        Window window = (Window) ((WeakReference) ((h3c) pncVar.c).b).get();
                        if (window != null) {
                            window.getDecorView().setVisibility(z2 ? 8 : 0);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public w86(pnc pncVar) {
        this.d = pncVar;
    }
}
