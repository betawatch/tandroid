// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wp1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;

    public /* synthetic */ wp1(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        jr1 jr1Var;
        byte b = this.a;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                wu1Var.nb = 0.0f;
                wu1Var.W7();
                break;
            case 1:
                s sVar = wu1Var.u3;
                if (sVar != null) {
                    sVar.setIsMessageTransition(false);
                    wu1Var.u3.v();
                    wu1Var.u3.setVisibility(4);
                    break;
                }
                break;
            case 2:
                wu1Var.ja = pm.M(30.0f);
                wu1Var.W7();
                break;
            case 3:
                if (wu1Var.fragmentView != null && (jr1Var = wu1Var.E0) != null) {
                    jr1Var.invalidate();
                    wu1Var.fragmentView.invalidate();
                    break;
                }
                break;
            case 4:
                wu1Var.V.setVisibility(4);
                break;
            case 5:
                if (animator.equals(wu1Var.z3)) {
                    wu1Var.z3 = null;
                    break;
                }
                break;
            case 6:
                if (animator.equals(wu1Var.z3)) {
                    wu1Var.z3 = null;
                    break;
                }
                break;
            case 7:
                if (animator.equals(wu1Var.A3)) {
                    wu1Var.B3 = 1.0f;
                    wu1Var.od();
                    wu1Var.A3 = null;
                    break;
                }
                break;
            case 8:
                if (animator.equals(wu1Var.A3)) {
                    wu1Var.B3 = 0.0f;
                    wu1Var.od();
                    wu1Var.A3 = null;
                    break;
                }
                break;
            case 9:
                wu1Var.fa = false;
                if (animator.equals(wu1Var.z3)) {
                    wu1Var.z3 = null;
                    break;
                }
                break;
            case 10:
                wu1Var.m5 = null;
                break;
            default:
                wu1Var.nb = 1.0f;
                wu1Var.e0.setVisibility(4);
                wu1Var.h1.setVisibility(4);
                wu1Var.W7();
                break;
        }
    }
}
