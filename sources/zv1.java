// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zv1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn7 b;

    public /* synthetic */ zv1(xn7 xn7Var, byte b) {
        this.a = b;
        this.b = xn7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xn7 xn7Var = this.b;
        switch (b) {
            case 0:
                xn7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                xn7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                xn7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
