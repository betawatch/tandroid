// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zm1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ zm1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1Var.Uc();
                break;
            case 1:
                gw1Var.gb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1Var.K7();
                break;
            case 2:
                gw1Var.gb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1Var.K7();
                break;
            case 3:
                gw1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1Var.Uc();
                break;
            default:
                gw1Var.c9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uu1 uu1Var = gw1Var.m1;
                if (uu1Var != null) {
                    uu1Var.invalidate();
                    gw1Var.A0.invalidate();
                    break;
                }
                break;
        }
    }
}
