// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
