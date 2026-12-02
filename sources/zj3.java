// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class zj3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ yk3 c;

    public /* synthetic */ zj3(yk3 yk3Var, float f, byte b) {
        this.a = b;
        this.c = yk3Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 0;
        yk3 yk3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                yk3Var.x3 = null;
                yk3Var.P = false;
                yk3Var.R = true;
                yk3Var.S = true;
                yk3Var.fragmentView.invalidate();
                yk3Var.A3 = -(gl.M((yk3Var.L ? 81 : 0) + 48) - f);
                yk3Var.f0[0].setTranslationY(0.0f);
                while (true) {
                    xk3[] xk3VarArr = yk3Var.f0;
                    if (i >= xk3VarArr.length) {
                        yk3Var.fragmentView.requestLayout();
                        lk3 lk3Var = yk3Var.Y;
                        if (lk3Var != null && yk3Var.b.f) {
                            lk3Var.r.requestFocus();
                            gl.F3(yk3Var.Y.r);
                            break;
                        }
                    } else {
                        xk3 xk3Var = xk3VarArr[i];
                        if (xk3Var != null) {
                            xk3Var.a.requestLayout();
                        }
                        i++;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                yk3Var.x3 = null;
                yk3Var.Q = 0;
                yk3Var.P = true;
                yk3Var.A3 = gl.M((yk3Var.L ? 81 : 0) + 48) - f;
                yk3Var.f0[0].setTranslationY(0.0f);
                int i2 = 0;
                while (true) {
                    xk3[] xk3VarArr2 = yk3Var.f0;
                    if (i2 >= xk3VarArr2.length) {
                        yk3Var.F0.l(false, 1.0f);
                        yk3Var.fragmentView.requestLayout();
                        break;
                    } else {
                        xk3 xk3Var2 = xk3VarArr2[i2];
                        if (xk3Var2 != null) {
                            xk3Var2.a.requestLayout();
                        }
                        i2++;
                    }
                }
        }
    }
}
