// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yr8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bs8 b;

    public /* synthetic */ yr8(bs8 bs8Var, byte b) {
        this.a = b;
        this.b = bs8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bs8 bs8Var = this.b;
        switch (b) {
            case 0:
                bs8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bs8Var.c(true);
                break;
            default:
                bs8Var.getClass();
                bs8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bs8Var.c(true);
                break;
        }
    }
}
