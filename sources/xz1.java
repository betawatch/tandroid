// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xz1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ w80 c;

    public /* synthetic */ xz1(w80 w80Var, boolean z, byte b) {
        this.a = b;
        this.c = w80Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int M;
        byte b = this.a;
        boolean z = this.b;
        w80 w80Var = this.c;
        switch (b) {
            case 0:
                f12 f12Var = (f12) w80Var.e;
                if (z) {
                    f12Var.E2.setVisibility(8);
                    M = pm.M(36.0f);
                } else {
                    f12Var.L2.setVisibility(8);
                    M = 0;
                }
                for (int i = 0; i < f12Var.J1.size(); i++) {
                    ((z12) f12Var.J1.valueAt(i)).setMeasureOffsetY(M);
                }
                if (((ValueAnimator) w80Var.b) == animator) {
                    w80Var.b = null;
                    break;
                }
                break;
            default:
                f12 f12Var2 = (f12) w80Var.e;
                f12Var2.I2 = z;
                if (!z) {
                    f12Var2.J2.setVisibility(8);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                f12 f12Var = (f12) this.c.e;
                if (this.b) {
                    f12Var.L2.setAlpha(0.0f);
                    f12Var.L2.setVisibility(0);
                    int M = pm.M(36.0f);
                    for (int i = 0; i < f12Var.J1.size(); i++) {
                        ((z12) f12Var.J1.valueAt(i)).setMeasureOffsetY(M);
                    }
                    break;
                } else {
                    f12Var.E2.setAlpha(0.0f);
                    f12Var.E2.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
