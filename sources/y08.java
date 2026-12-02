// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
