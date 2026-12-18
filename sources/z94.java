// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class z94 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ca4 b;

    public /* synthetic */ z94(ca4 ca4Var, byte b) {
        this.a = b;
        this.b = ca4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ca4 ca4Var = this.b;
        switch (b) {
            case 0:
                if (animator == ca4Var.f0) {
                    ca4Var.f0 = null;
                    break;
                }
                break;
            case 1:
                if (animator == ca4Var.g0) {
                    ca4Var.g0 = null;
                    break;
                }
                break;
            case 2:
                if (animator == ca4Var.U) {
                    ca4Var.U = null;
                    ca4Var.T = 0.0f;
                    break;
                }
                break;
            case 3:
                if (animator == ca4Var.V) {
                    ca4Var.V = null;
                    break;
                }
                break;
            default:
                if (!ca4Var.q0) {
                    cm.E2(ca4Var.M);
                    ca4Var.M = null;
                    break;
                }
                break;
        }
    }
}
