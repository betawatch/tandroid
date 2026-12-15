// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class v88 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ o98 c;

    public /* synthetic */ v88(o98 o98Var, boolean z, byte b) {
        this.a = b;
        this.c = o98Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        o98 o98Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = o98Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    o98Var.N = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = o98Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    o98Var.N = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        o98 o98Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = o98Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        o98Var.O.setVisibility(4);
                        break;
                    } else {
                        o98Var.M.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = o98Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        o98Var.Q.setVisibility(4);
                        break;
                    } else {
                        o98Var.P.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
