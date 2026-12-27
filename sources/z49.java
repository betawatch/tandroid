// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z49 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f59 b;

    public /* synthetic */ z49(f59 f59Var, byte b) {
        this.a = b;
        this.b = f59Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        f59 f59Var = this.b;
        switch (b) {
            case 0:
                f59Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f59Var.invalidate();
                break;
            case 1:
                f59Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = f59Var.M + an.M(28.0f);
                float M2 = f59Var.N + an.M(52.0f);
                float f = f59Var.H;
                f59Var.K = M - (M * f);
                f59Var.L = M2 - (f * M2);
                f59Var.invalidate();
                break;
            case 2:
                f59Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (an.q.x - an.M(36.0f)) - an.M(52.0f);
                c59 c59Var = f59Var.c;
                c59Var.getLayoutParams().width = an.M(52.0f) + ((int) (M3 * f59Var.I));
                c59Var.requestLayout();
                break;
            default:
                f59Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f59Var.e();
                break;
        }
    }
}
