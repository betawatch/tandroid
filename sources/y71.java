// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class y71 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z71 b;

    public /* synthetic */ y71(z71 z71Var, byte b) {
        this.a = b;
        this.b = z71Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z71 z71Var = this.b;
        switch (b) {
            case 0:
                z71Var.Q = false;
                z71Var.e.t(null, false, true);
                break;
            default:
                z71Var.a0 = 1.0f;
                z71Var.invalidate();
                break;
        }
    }
}
