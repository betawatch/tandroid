// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class v68 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w68 b;

    public /* synthetic */ v68(w68 w68Var, byte b) {
        this.a = b;
        this.b = w68Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w68 w68Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) w68Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    w68Var.e = null;
                    break;
                }
                break;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) w68Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    w68Var.e = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) w68Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    w68Var.e = null;
                    break;
                }
                break;
        }
    }
}
