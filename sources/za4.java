// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class za4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cb4 b;

    public /* synthetic */ za4(cb4 cb4Var, byte b) {
        this.a = b;
        this.b = cb4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cb4 cb4Var = this.b;
        switch (b) {
            case 0:
                if (animator == cb4Var.f0) {
                    cb4Var.f0 = null;
                    break;
                }
                break;
            case 1:
                if (animator == cb4Var.g0) {
                    cb4Var.g0 = null;
                    break;
                }
                break;
            case 2:
                if (animator == cb4Var.U) {
                    cb4Var.U = null;
                    cb4Var.T = 0.0f;
                    break;
                }
                break;
            case 3:
                if (animator == cb4Var.V) {
                    cb4Var.V = null;
                    break;
                }
                break;
            default:
                if (!cb4Var.q0) {
                    an.F2(cb4Var.M);
                    cb4Var.M = null;
                    break;
                }
                break;
        }
    }
}
