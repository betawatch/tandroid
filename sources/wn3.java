// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wn3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn3 b;

    public /* synthetic */ wn3(xn3 xn3Var, byte b) {
        this.a = b;
        this.b = xn3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xn3 xn3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = xn3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == xn3Var.e) {
                    xn3Var.e = null;
                    break;
                }
                break;
            default:
                Runnable runnable2 = xn3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == xn3Var.e) {
                    xn3Var.e = null;
                    break;
                }
                break;
        }
    }
}
