// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vc9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ gd9 b;

    public vc9(gd9 gd9Var, float f) {
        this.b = gd9Var;
        this.a = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        gd9 gd9Var = this.b;
        gd9Var.p0 = floatValue;
        gd9Var.o0 = (1.0f - floatValue) * this.a;
        gd9Var.invalidate();
    }
}
