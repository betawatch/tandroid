// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class we9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ hf9 b;

    public we9(hf9 hf9Var, float f) {
        this.b = hf9Var;
        this.a = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        hf9 hf9Var = this.b;
        hf9Var.p0 = floatValue;
        hf9Var.o0 = (1.0f - floatValue) * this.a;
        hf9Var.invalidate();
    }
}
