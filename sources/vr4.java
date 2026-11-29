// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vr4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wr4 b;

    public /* synthetic */ vr4(wr4 wr4Var, byte b) {
        this.a = b;
        this.b = wr4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wr4 wr4Var = this.b;
        switch (b) {
            case 0:
                op7.f(wr4Var.r.a).j(wr4Var.f);
                wr4Var.requestLayout();
                break;
            default:
                wr4Var.d = null;
                wr4Var.a = null;
                wr4Var.b = false;
                break;
        }
    }
}
