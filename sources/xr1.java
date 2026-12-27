// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xr1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;

    public /* synthetic */ xr1(qx1 qx1Var, byte b) {
        this.a = b;
        this.b = qx1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ot1 ot1Var;
        byte b = this.a;
        qx1 qx1Var = this.b;
        switch (b) {
            case 0:
                qx1Var.nb = 0.0f;
                qx1Var.W7();
                break;
            case 1:
                s sVar = qx1Var.u3;
                if (sVar != null) {
                    sVar.setIsMessageTransition(false);
                    qx1Var.u3.v();
                    qx1Var.u3.setVisibility(4);
                    break;
                }
                break;
            case 2:
                qx1Var.ja = an.M(30.0f);
                qx1Var.W7();
                break;
            case 3:
                if (qx1Var.fragmentView != null && (ot1Var = qx1Var.E0) != null) {
                    ot1Var.invalidate();
                    qx1Var.fragmentView.invalidate();
                    break;
                }
                break;
            case 4:
                qx1Var.V.setVisibility(4);
                break;
            case 5:
                if (animator.equals(qx1Var.z3)) {
                    qx1Var.z3 = null;
                    break;
                }
                break;
            case 6:
                if (animator.equals(qx1Var.z3)) {
                    qx1Var.z3 = null;
                    break;
                }
                break;
            case 7:
                if (animator.equals(qx1Var.A3)) {
                    qx1Var.B3 = 1.0f;
                    qx1Var.md();
                    qx1Var.A3 = null;
                    break;
                }
                break;
            case 8:
                if (animator.equals(qx1Var.A3)) {
                    qx1Var.B3 = 0.0f;
                    qx1Var.md();
                    qx1Var.A3 = null;
                    break;
                }
                break;
            case 9:
                qx1Var.fa = false;
                if (animator.equals(qx1Var.z3)) {
                    qx1Var.z3 = null;
                    break;
                }
                break;
            case 10:
                qx1Var.m5 = null;
                break;
            default:
                qx1Var.nb = 1.0f;
                qx1Var.e0.setVisibility(4);
                qx1Var.h1.setVisibility(4);
                qx1Var.W7();
                break;
        }
    }
}
