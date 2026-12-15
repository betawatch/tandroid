// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vw8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax8 b;

    public /* synthetic */ vw8(ax8 ax8Var, byte b) {
        this.a = b;
        this.b = ax8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ax8 ax8Var = this.b;
        switch (b) {
            case 0:
                ax8Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ax8Var.invalidate();
                break;
            case 1:
                ax8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = ax8Var.J + bm.M(28.0f);
                float M2 = ax8Var.K + bm.M(52.0f);
                float f = ax8Var.E;
                ax8Var.H = M - (M * f);
                ax8Var.I = M2 - (f * M2);
                ax8Var.invalidate();
                break;
            case 2:
                ax8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (bm.q.x - bm.M(36.0f)) - bm.M(52.0f);
                yw8 yw8Var = ax8Var.c;
                yw8Var.getLayoutParams().width = bm.M(52.0f) + ((int) (M3 * ax8Var.F));
                yw8Var.requestLayout();
                break;
            default:
                ax8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ax8Var.e();
                break;
        }
    }
}
