// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vh5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg5 b;
    public final /* synthetic */ xh5 c;

    public /* synthetic */ vh5(xh5 xh5Var, wg5 wg5Var, byte b) {
        this.a = b;
        this.c = xh5Var;
        this.b = wg5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xh5 xh5Var = this.c;
        wg5 wg5Var = this.b;
        switch (b) {
            case 0:
                xh5Var.O0 = null;
                wg5Var.F = false;
                wg5 wg5Var2 = xh5Var.F;
                if (wg5Var2 != null) {
                    if (wg5Var2.getParent() != null) {
                        xh5Var.removeView(xh5Var.F);
                        xh5Var.F.e();
                    }
                    xh5Var.F = null;
                    break;
                }
                break;
            case 1:
                xh5Var.y.e();
                xh5Var.r = null;
                wg5Var.r = false;
                if (!xh5Var.b) {
                    xh5Var.d();
                    xh5Var.E = null;
                    xh5Var.d = 0L;
                }
                xh5Var.c = xh5Var.b ? 1.0f : 0.0f;
                xh5Var.j();
                xh5Var.g(false);
                if (!xh5Var.b) {
                    xh5Var.l0.setVisibility(8);
                    xh5Var.m0.setVisibility(8);
                    xh5Var.f0.setVisibility(8);
                    xh5Var.g0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (wg5Var.getParent() != null) {
                    xh5Var.removeView(wg5Var);
                    wg5Var.e();
                    break;
                }
                break;
            default:
                if (wg5Var.getParent() != null) {
                    xh5Var.removeView(wg5Var);
                    wg5Var.e();
                    break;
                }
                break;
        }
    }
}
