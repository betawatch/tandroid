// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zf8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ rg8 c;

    public /* synthetic */ zf8(rg8 rg8Var, boolean z, byte b) {
        this.a = b;
        this.c = rg8Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        rg8 rg8Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = rg8Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    rg8Var.Q = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = rg8Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    rg8Var.Q = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        rg8 rg8Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = rg8Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        rg8Var.R.setVisibility(4);
                        break;
                    } else {
                        rg8Var.P.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = rg8Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        rg8Var.T.setVisibility(4);
                        break;
                    } else {
                        rg8Var.S.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
