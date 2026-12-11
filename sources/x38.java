// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class x38 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ec9 b;

    public /* synthetic */ x38(ec9 ec9Var, byte b) {
        this.a = b;
        this.b = ec9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ec9 ec9Var = this.b;
        switch (b) {
            case 0:
                am.E2(ec9Var);
                break;
            case 1:
                super.onAnimationEnd(animator);
                ec9Var.M0.e();
                break;
            default:
                super.onAnimationEnd(animator);
                ec9Var.R = null;
                ec9Var.o0 = 0.0f;
                ec9Var.m0 = null;
                ec9Var.invalidate();
                break;
        }
    }
}
