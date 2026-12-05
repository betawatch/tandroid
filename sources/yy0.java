// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yy0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fz0 b;

    public /* synthetic */ yy0(fz0 fz0Var, byte b) {
        this.a = b;
        this.b = fz0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fz0 fz0Var = this.b;
        switch (b) {
            case 0:
                fz0Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fz0Var.invalidate();
                break;
            case 1:
                fz0Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            default:
                fz0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fz0Var.invalidate();
                break;
        }
    }
}
