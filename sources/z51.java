// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class z51 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a61 b;

    public /* synthetic */ z51(a61 a61Var, byte b) {
        this.a = b;
        this.b = a61Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a61 a61Var = this.b;
        switch (b) {
            case 0:
                a61Var.N = false;
                a61Var.e.t(null, false, true);
                break;
            default:
                a61Var.U = 1.0f;
                a61Var.invalidate();
                break;
        }
    }
}
