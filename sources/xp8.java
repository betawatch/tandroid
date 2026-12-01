// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xp8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bq8 b;

    public /* synthetic */ xp8(bq8 bq8Var, byte b) {
        this.a = b;
        this.b = bq8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bq8 bq8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bq8Var.E2.getLayoutParams().height = gl.V1(floatValue, bq8Var.F2[0].getHeight(), bq8Var.F2[1].getHeight());
                bq8Var.E2.requestLayout();
                break;
            default:
                bq8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bq8Var.c.invalidate();
                break;
        }
    }
}
