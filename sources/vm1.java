// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vm1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ lm1 c;

    public /* synthetic */ vm1(gw1 gw1Var, lm1 lm1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = lm1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lm1 lm1Var = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1Var.ca = bm.M(30.0f) * floatValue;
                gw1Var.K7();
                lm1Var.setAlpha(floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1Var.ca = bm.M(30.0f) * floatValue2;
                gw1Var.K7();
                gw1Var.M7();
                lm1Var.setAlpha(floatValue2);
                break;
        }
    }
}
