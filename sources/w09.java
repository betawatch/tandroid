// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w09 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b19 b;

    public /* synthetic */ w09(b19 b19Var, byte b) {
        this.a = b;
        this.b = b19Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        b19 b19Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b19Var.R = floatValue;
                b19Var.r.setUseGyroscope(floatValue);
                break;
            default:
                b19Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b19Var.e();
                break;
        }
    }
}
