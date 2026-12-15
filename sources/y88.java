// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class y88 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ r98 c;

    public /* synthetic */ y88(r98 r98Var, boolean z, byte b) {
        this.a = b;
        this.c = r98Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        r98 r98Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = r98Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    r98Var.N = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = r98Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    r98Var.N = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        r98 r98Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = r98Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        r98Var.O.setVisibility(4);
                        break;
                    } else {
                        r98Var.M.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = r98Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        r98Var.Q.setVisibility(4);
                        break;
                    } else {
                        r98Var.P.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
