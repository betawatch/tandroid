// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vn3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn3 b;

    public /* synthetic */ vn3(xn3 xn3Var, byte b) {
        this.a = b;
        this.b = xn3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xn3 xn3Var = this.b;
        switch (b) {
            case 0:
                xn3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xn3Var.requestLayout();
                ov2 ov2Var = xn3Var.c;
                if (ov2Var != null) {
                    ov2Var.accept(Float.valueOf(xn3Var.a));
                    break;
                }
                break;
            default:
                xn3Var.getClass();
                xn3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xn3Var.requestLayout();
                ov2 ov2Var2 = xn3Var.c;
                if (ov2Var2 != null) {
                    ov2Var2.accept(Float.valueOf(xn3Var.a));
                    break;
                }
                break;
        }
    }
}
