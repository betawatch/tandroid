// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yd5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ee5 b;

    public /* synthetic */ yd5(ee5 ee5Var, byte b) {
        this.a = b;
        this.b = ee5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        ee5 ee5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ee5Var.a0 = floatValue;
                ee5Var.b0.setAlpha(floatValue);
                ee5Var.a.invalidate();
                break;
            default:
                ae5 ae5Var = ee5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !ee5Var.I0) {
                    ee5Var.x0.setAlpha(1.0f);
                    ee5Var.I0 = true;
                    ae5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                ee5Var.x0.setRotationY(f);
                ae5Var.d.setRotationY(f);
                break;
        }
    }
}
