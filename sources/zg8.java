// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zg8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ rh8 c;

    public /* synthetic */ zg8(rh8 rh8Var, boolean z, byte b) {
        this.a = b;
        this.c = rh8Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        rh8 rh8Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = rh8Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    rh8Var.Q = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = rh8Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    rh8Var.Q = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        rh8 rh8Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = rh8Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        rh8Var.R.setVisibility(4);
                        break;
                    } else {
                        rh8Var.P.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = rh8Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        rh8Var.T.setVisibility(4);
                        break;
                    } else {
                        rh8Var.S.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
