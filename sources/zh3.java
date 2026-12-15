// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ki3 b;

    public /* synthetic */ zh3(ki3 ki3Var, byte b) {
        this.a = b;
        this.b = ki3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ki3 ki3Var = this.b;
        switch (b) {
            case 0:
                ki3Var.V3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki3Var.invalidate();
                break;
            case 1:
                ki3Var.W3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki3Var.invalidate();
                break;
            default:
                ki3Var.y4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki3Var.invalidate();
                break;
        }
    }
}
