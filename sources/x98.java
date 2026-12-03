// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x98 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nb8 b;

    public /* synthetic */ x98(nb8 nb8Var, byte b) {
        this.a = b;
        this.b = nb8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nb8 nb8Var = this.b;
        switch (b) {
            case 0:
                nb8Var.B2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nb8Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nb8Var.n3 = floatValue;
                nb8Var.l3.setTransitionProgress(floatValue);
                break;
            default:
                nb8Var.F0(valueAnimator);
                break;
        }
    }
}
