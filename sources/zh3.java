// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
