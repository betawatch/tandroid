// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class z88 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ s98 c;

    public /* synthetic */ z88(s98 s98Var, boolean z, byte b) {
        this.a = b;
        this.c = s98Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        s98 s98Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = s98Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    s98Var.N = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = s98Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    s98Var.N = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        s98 s98Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = s98Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        s98Var.O.setVisibility(4);
                        break;
                    } else {
                        s98Var.M.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = s98Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        s98Var.Q.setVisibility(4);
                        break;
                    } else {
                        s98Var.P.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
