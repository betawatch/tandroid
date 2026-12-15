// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xj4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ek4 b;

    public /* synthetic */ xj4(ek4 ek4Var, byte b) {
        this.a = b;
        this.b = ek4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ek4 ek4Var = this.b;
        switch (b) {
            case 0:
                ek4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ek4Var.invalidate();
                break;
            default:
                ek4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ek4Var.invalidate();
                break;
        }
    }
}
