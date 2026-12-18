// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wj9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ hk9 b;

    public wj9(hk9 hk9Var, float f) {
        this.b = hk9Var;
        this.a = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        hk9 hk9Var = this.b;
        hk9Var.s0 = floatValue;
        hk9Var.r0 = (1.0f - floatValue) * this.a;
        hk9Var.invalidate();
    }
}
