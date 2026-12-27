// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vq3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wq3 b;

    public /* synthetic */ vq3(wq3 wq3Var, byte b) {
        this.a = b;
        this.b = wq3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wq3 wq3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = wq3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == wq3Var.e) {
                    wq3Var.e = null;
                    break;
                }
                break;
            default:
                Runnable runnable2 = wq3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == wq3Var.e) {
                    wq3Var.e = null;
                    break;
                }
                break;
        }
    }
}
