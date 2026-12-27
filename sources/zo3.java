// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zo3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ yp3 c;

    public /* synthetic */ zo3(yp3 yp3Var, float f, byte b) {
        this.a = b;
        this.c = yp3Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 0;
        yp3 yp3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                yp3Var.A3 = null;
                yp3Var.S = false;
                yp3Var.U = true;
                yp3Var.V = true;
                yp3Var.fragmentView.invalidate();
                yp3Var.D3 = -(an.M((yp3Var.O ? 81 : 0) + 48) - f);
                yp3Var.i0[0].setTranslationY(0.0f);
                while (true) {
                    xp3[] xp3VarArr = yp3Var.i0;
                    if (i >= xp3VarArr.length) {
                        yp3Var.fragmentView.requestLayout();
                        lp3 lp3Var = yp3Var.b0;
                        if (lp3Var != null && yp3Var.b.f) {
                            lp3Var.r.requestFocus();
                            an.J3(yp3Var.b0.r);
                            break;
                        }
                    } else {
                        xp3 xp3Var = xp3VarArr[i];
                        if (xp3Var != null) {
                            xp3Var.a.requestLayout();
                        }
                        i++;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                yp3Var.A3 = null;
                yp3Var.T = 0;
                yp3Var.S = true;
                yp3Var.D3 = an.M((yp3Var.O ? 81 : 0) + 48) - f;
                yp3Var.i0[0].setTranslationY(0.0f);
                int i2 = 0;
                while (true) {
                    xp3[] xp3VarArr2 = yp3Var.i0;
                    if (i2 >= xp3VarArr2.length) {
                        yp3Var.I0.l(false, 1.0f);
                        yp3Var.fragmentView.requestLayout();
                        break;
                    } else {
                        xp3 xp3Var2 = xp3VarArr2[i2];
                        if (xp3Var2 != null) {
                            xp3Var2.a.requestLayout();
                        }
                        i2++;
                    }
                }
        }
    }
}
