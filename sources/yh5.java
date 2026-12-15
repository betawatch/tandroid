// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class yh5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zh5 b;

    public /* synthetic */ yh5(zh5 zh5Var, byte b) {
        this.a = b;
        this.b = zh5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zh5 zh5Var = this.b;
        switch (b) {
            case 0:
                zh5Var.O0 = null;
                zh5Var.E.F = false;
                yg5 yg5Var = zh5Var.F;
                if (yg5Var != null) {
                    if (yg5Var.getParent() != null) {
                        zh5Var.removeView(zh5Var.F);
                        zh5Var.F.e();
                    }
                    zh5Var.F = null;
                    break;
                }
                break;
            case 1:
                super.onAnimationEnd(animator);
                zh5Var.K0 = null;
                zh5Var.J0 = 0.0f;
                zh5Var.invalidate();
                break;
            default:
                zh5Var.C0 = null;
                zh5Var.z0 = 1.0f;
                zh5Var.s0 = 0.0f;
                zh5Var.t0 = 0.0f;
                zh5Var.invalidate();
                break;
        }
    }
}
