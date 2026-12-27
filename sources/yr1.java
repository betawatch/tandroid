// default package

import android.animation.AnimatorSet;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;

    public /* synthetic */ yr1(qx1 qx1Var, byte b) {
        this.a = b;
        this.b = qx1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u22 u22Var;
        FrameLayout frameLayout;
        byte b = this.a;
        qx1 qx1Var = this.b;
        switch (b) {
            case 0:
                if (qx1Var.h3 == this && (u22Var = qx1Var.f1) != null && (frameLayout = qx1Var.g3) != null) {
                    u22Var.j(frameLayout, false, true);
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet = qx1Var.Ea;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    qx1Var.Ea.start();
                    break;
                }
                break;
        }
    }
}
