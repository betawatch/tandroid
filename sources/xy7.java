// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xy7 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x69 b;

    public /* synthetic */ xy7(x69 x69Var, byte b) {
        this.a = b;
        this.b = x69Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x69 x69Var = this.b;
        switch (b) {
            case 0:
                hm.B2(x69Var);
                break;
            case 1:
                super.onAnimationEnd(animator);
                x69Var.M0.e();
                break;
            default:
                super.onAnimationEnd(animator);
                x69Var.R = null;
                x69Var.o0 = 0.0f;
                x69Var.m0 = null;
                x69Var.invalidate();
                break;
        }
    }
}
