// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class x38 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y38 b;

    public /* synthetic */ x38(y38 y38Var, byte b) {
        this.a = b;
        this.b = y38Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y38 y38Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) y38Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    y38Var.e = null;
                    break;
                }
                break;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) y38Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    y38Var.e = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) y38Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    y38Var.e = null;
                    break;
                }
                break;
        }
    }
}
