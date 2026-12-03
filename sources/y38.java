// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class y38 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z38 b;

    public /* synthetic */ y38(z38 z38Var, byte b) {
        this.a = b;
        this.b = z38Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z38 z38Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) z38Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    z38Var.e = null;
                    break;
                }
                break;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) z38Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    z38Var.e = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) z38Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    z38Var.e = null;
                    break;
                }
                break;
        }
    }
}
