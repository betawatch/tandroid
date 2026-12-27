// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yr1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;

    public /* synthetic */ yr1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        pt1 pt1Var;
        byte b = this.a;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                rx1Var.nb = 0.0f;
                rx1Var.W7();
                break;
            case 1:
                s sVar = rx1Var.u3;
                if (sVar != null) {
                    sVar.setIsMessageTransition(false);
                    rx1Var.u3.v();
                    rx1Var.u3.setVisibility(4);
                    break;
                }
                break;
            case 2:
                rx1Var.ja = an.M(30.0f);
                rx1Var.W7();
                break;
            case 3:
                if (rx1Var.fragmentView != null && (pt1Var = rx1Var.E0) != null) {
                    pt1Var.invalidate();
                    rx1Var.fragmentView.invalidate();
                    break;
                }
                break;
            case 4:
                rx1Var.V.setVisibility(4);
                break;
            case 5:
                if (animator.equals(rx1Var.z3)) {
                    rx1Var.z3 = null;
                    break;
                }
                break;
            case 6:
                if (animator.equals(rx1Var.z3)) {
                    rx1Var.z3 = null;
                    break;
                }
                break;
            case 7:
                if (animator.equals(rx1Var.A3)) {
                    rx1Var.B3 = 1.0f;
                    rx1Var.md();
                    rx1Var.A3 = null;
                    break;
                }
                break;
            case 8:
                if (animator.equals(rx1Var.A3)) {
                    rx1Var.B3 = 0.0f;
                    rx1Var.md();
                    rx1Var.A3 = null;
                    break;
                }
                break;
            case 9:
                rx1Var.fa = false;
                if (animator.equals(rx1Var.z3)) {
                    rx1Var.z3 = null;
                    break;
                }
                break;
            case 10:
                rx1Var.m5 = null;
                break;
            default:
                rx1Var.nb = 1.0f;
                rx1Var.e0.setVisibility(4);
                rx1Var.h1.setVisibility(4);
                rx1Var.W7();
                break;
        }
    }
}
