// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wf5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yf5 b;

    public /* synthetic */ wf5(yf5 yf5Var, byte b) {
        this.a = b;
        this.b = yf5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yf5 yf5Var = this.b;
        switch (b) {
            case 0:
                if (yf5Var.c0 == animator) {
                    yf5Var.c0 = null;
                    yf5Var.b();
                    break;
                }
                break;
            default:
                if (yf5Var.b0 == animator) {
                    yf5Var.b0 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                xf5 xf5Var = this.b.a0;
                if (xf5Var != null) {
                    ((qe8) xf5Var).a.f0.requestLayout();
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
