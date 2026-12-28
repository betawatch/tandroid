// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xm1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ om1 c;

    public /* synthetic */ xm1(yv1 yv1Var, om1 om1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = om1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        om1 om1Var = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv1Var.ja = nm.M(30.0f) * floatValue;
                yv1Var.W7();
                om1Var.setAlpha(floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv1Var.ja = nm.M(30.0f) * floatValue2;
                yv1Var.W7();
                yv1Var.Y7();
                om1Var.setAlpha(floatValue2);
                break;
        }
    }
}
