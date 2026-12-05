// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xh5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zh5 b;

    public /* synthetic */ xh5(zh5 zh5Var, byte b) {
        this.a = b;
        this.b = zh5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zh5 zh5Var = this.b;
        switch (b) {
            case 0:
                if (zh5Var.c0 == animator) {
                    zh5Var.c0 = null;
                    zh5Var.b();
                    break;
                }
                break;
            default:
                if (zh5Var.b0 == animator) {
                    zh5Var.b0 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                yh5 yh5Var = this.b.a0;
                if (yh5Var != null) {
                    ((sh8) yh5Var).a.f0.requestLayout();
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
