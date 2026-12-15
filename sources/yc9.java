// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yc9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ jd9 b;

    public yc9(jd9 jd9Var, float f) {
        this.b = jd9Var;
        this.a = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        jd9 jd9Var = this.b;
        jd9Var.p0 = floatValue;
        jd9Var.o0 = (1.0f - floatValue) * this.a;
        jd9Var.invalidate();
    }
}
