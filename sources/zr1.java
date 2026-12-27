// default package

import android.animation.AnimatorSet;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;

    public /* synthetic */ zr1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v22 v22Var;
        FrameLayout frameLayout;
        byte b = this.a;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                if (rx1Var.h3 == this && (v22Var = rx1Var.f1) != null && (frameLayout = rx1Var.g3) != null) {
                    v22Var.j(frameLayout, false, true);
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet = rx1Var.Ea;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    rx1Var.Ea.start();
                    break;
                }
                break;
        }
    }
}
