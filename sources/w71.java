// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w71 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y71 b;

    public /* synthetic */ w71(y71 y71Var, byte b) {
        this.a = b;
        this.b = y71Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y71 y71Var = this.b;
        switch (b) {
            case 0:
                y71Var.a0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                y71Var.invalidate();
                break;
            case 1:
                y71Var.g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y71Var.invalidate();
                break;
            case 2:
                y71Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y71Var.invalidate();
                break;
            case 3:
                y71Var.getClass();
                y71Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y71Var.invalidate();
                break;
            default:
                y71Var.getClass();
                y71Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y71Var.invalidate();
                break;
        }
    }
}
