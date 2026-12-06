// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xa9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ ib9 b;

    public xa9(ib9 ib9Var, float f) {
        this.b = ib9Var;
        this.a = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ib9 ib9Var = this.b;
        ib9Var.p0 = floatValue;
        ib9Var.o0 = (1.0f - floatValue) * this.a;
        ib9Var.invalidate();
    }
}
