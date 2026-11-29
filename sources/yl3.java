// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yl3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zl3 b;

    public /* synthetic */ yl3(zl3 zl3Var, byte b) {
        this.a = b;
        this.b = zl3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zl3 zl3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = zl3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == zl3Var.e) {
                    zl3Var.e = null;
                    break;
                }
                break;
            default:
                Runnable runnable2 = zl3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == zl3Var.e) {
                    zl3Var.e = null;
                    break;
                }
                break;
        }
    }
}
