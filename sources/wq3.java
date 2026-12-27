// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wq3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xq3 b;

    public /* synthetic */ wq3(xq3 xq3Var, byte b) {
        this.a = b;
        this.b = xq3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xq3 xq3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = xq3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == xq3Var.e) {
                    xq3Var.e = null;
                    break;
                }
                break;
            default:
                Runnable runnable2 = xq3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == xq3Var.e) {
                    xq3Var.e = null;
                    break;
                }
                break;
        }
    }
}
