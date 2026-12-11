// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yg5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zg5 b;

    public /* synthetic */ yg5(zg5 zg5Var, byte b) {
        this.a = b;
        this.b = zg5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zg5 zg5Var = this.b;
        switch (b) {
            case 0:
                zg5Var.O0 = null;
                zg5Var.E.F = false;
                yf5 yf5Var = zg5Var.F;
                if (yf5Var != null) {
                    if (yf5Var.getParent() != null) {
                        zg5Var.removeView(zg5Var.F);
                        zg5Var.F.e();
                    }
                    zg5Var.F = null;
                    break;
                }
                break;
            case 1:
                super.onAnimationEnd(animator);
                zg5Var.K0 = null;
                zg5Var.J0 = 0.0f;
                zg5Var.invalidate();
                break;
            default:
                zg5Var.C0 = null;
                zg5Var.z0 = 1.0f;
                zg5Var.s0 = 0.0f;
                zg5Var.t0 = 0.0f;
                zg5Var.invalidate();
                break;
        }
    }
}
