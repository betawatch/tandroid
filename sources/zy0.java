// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zy0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gz0 b;

    public /* synthetic */ zy0(gz0 gz0Var, byte b) {
        this.a = b;
        this.b = gz0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gz0 gz0Var = this.b;
        switch (b) {
            case 0:
                gz0Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gz0Var.invalidate();
                break;
            case 1:
                gz0Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            default:
                gz0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gz0Var.invalidate();
                break;
        }
    }
}
