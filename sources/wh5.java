// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wh5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xh5 b;

    public /* synthetic */ wh5(xh5 xh5Var, byte b) {
        this.a = b;
        this.b = xh5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xh5 xh5Var = this.b;
        switch (b) {
            case 0:
                xh5Var.O0 = null;
                xh5Var.E.F = false;
                wg5 wg5Var = xh5Var.F;
                if (wg5Var != null) {
                    if (wg5Var.getParent() != null) {
                        xh5Var.removeView(xh5Var.F);
                        xh5Var.F.e();
                    }
                    xh5Var.F = null;
                    break;
                }
                break;
            case 1:
                super.onAnimationEnd(animator);
                xh5Var.K0 = null;
                xh5Var.J0 = 0.0f;
                xh5Var.invalidate();
                break;
            default:
                xh5Var.C0 = null;
                xh5Var.z0 = 1.0f;
                xh5Var.s0 = 0.0f;
                xh5Var.t0 = 0.0f;
                xh5Var.invalidate();
                break;
        }
    }
}
