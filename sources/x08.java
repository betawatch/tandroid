// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class x08 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y89 b;

    public /* synthetic */ x08(y89 y89Var, byte b) {
        this.a = b;
        this.b = y89Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y89 y89Var = this.b;
        switch (b) {
            case 0:
                gl.C2(y89Var);
                break;
            case 1:
                super.onAnimationEnd(animator);
                y89Var.M0.e();
                break;
            default:
                super.onAnimationEnd(animator);
                y89Var.R = null;
                y89Var.o0 = 0.0f;
                y89Var.m0 = null;
                y89Var.invalidate();
                break;
        }
    }
}
