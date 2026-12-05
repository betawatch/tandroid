// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vr8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zr8 b;

    public /* synthetic */ vr8(zr8 zr8Var, byte b) {
        this.a = b;
        this.b = zr8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zr8 zr8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zr8Var.E2.getLayoutParams().height = pl.W1(floatValue, zr8Var.F2[0].getHeight(), zr8Var.F2[1].getHeight());
                zr8Var.E2.requestLayout();
                break;
            default:
                zr8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zr8Var.c.invalidate();
                break;
        }
    }
}
