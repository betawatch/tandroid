// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class va8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ mb8 c;

    public /* synthetic */ va8(mb8 mb8Var, boolean z, byte b) {
        this.a = b;
        this.c = mb8Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        mb8 mb8Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = mb8Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    mb8Var.Q = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = mb8Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    mb8Var.Q = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        mb8 mb8Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = mb8Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        mb8Var.R.setVisibility(4);
                        break;
                    } else {
                        mb8Var.P.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = mb8Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        mb8Var.T.setVisibility(4);
                        break;
                    } else {
                        mb8Var.S.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
