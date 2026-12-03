// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y51 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a61 b;

    public /* synthetic */ y51(a61 a61Var, byte b) {
        this.a = b;
        this.b = a61Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        a61 a61Var = this.b;
        switch (b) {
            case 0:
                a61Var.U = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                a61Var.invalidate();
                break;
            case 1:
                a61Var.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a61Var.invalidate();
                break;
            case 2:
                a61Var.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a61Var.invalidate();
                break;
            case 3:
                a61Var.getClass();
                a61Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a61Var.invalidate();
                break;
            default:
                a61Var.getClass();
                a61Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a61Var.invalidate();
                break;
        }
    }
}
