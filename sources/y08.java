// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class y08 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a99 b;

    public /* synthetic */ y08(a99 a99Var, byte b) {
        this.a = b;
        this.b = a99Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a99 a99Var = this.b;
        switch (b) {
            case 0:
                gl.C2(a99Var);
                break;
            case 1:
                super.onAnimationEnd(animator);
                a99Var.M0.e();
                break;
            default:
                super.onAnimationEnd(animator);
                a99Var.R = null;
                a99Var.o0 = 0.0f;
                a99Var.m0 = null;
                a99Var.invalidate();
                break;
        }
    }
}
