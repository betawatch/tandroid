// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xr8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ as8 b;

    public /* synthetic */ xr8(as8 as8Var, byte b) {
        this.a = b;
        this.b = as8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        as8 as8Var = this.b;
        switch (b) {
            case 0:
                as8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                as8Var.c(true);
                break;
            default:
                as8Var.getClass();
                as8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                as8Var.c(true);
                break;
        }
    }
}
