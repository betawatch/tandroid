// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xr9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ as9 b;

    public /* synthetic */ xr9(as9 as9Var, byte b) {
        this.a = b;
        this.b = as9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        as9 as9Var = this.b;
        switch (b) {
            case 0:
                as9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                as9Var.g();
                break;
            default:
                as9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                as9Var.g();
                break;
        }
    }
}
