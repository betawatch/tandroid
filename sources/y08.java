// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class y08 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z08 b;

    public /* synthetic */ y08(z08 z08Var, byte b) {
        this.a = b;
        this.b = z08Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z08 z08Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) z08Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    z08Var.e = null;
                    break;
                }
                break;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) z08Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    z08Var.e = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) z08Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    z08Var.e = null;
                    break;
                }
                break;
        }
    }
}
