// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x71 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z71 b;

    public /* synthetic */ x71(z71 z71Var, byte b) {
        this.a = b;
        this.b = z71Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z71 z71Var = this.b;
        switch (b) {
            case 0:
                z71Var.a0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                z71Var.invalidate();
                break;
            case 1:
                z71Var.g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z71Var.invalidate();
                break;
            case 2:
                z71Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z71Var.invalidate();
                break;
            case 3:
                z71Var.getClass();
                z71Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z71Var.invalidate();
                break;
            default:
                z71Var.getClass();
                z71Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z71Var.invalidate();
                break;
        }
    }
}
