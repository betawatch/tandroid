// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yg8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah8 b;

    public /* synthetic */ yg8(ah8 ah8Var, byte b) {
        this.a = b;
        this.b = ah8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ah8 ah8Var = this.b;
        switch (b) {
            case 0:
                ah8Var.s = null;
                break;
            default:
                ah8Var.w = null;
                break;
        }
    }
}
