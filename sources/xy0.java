// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xy0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ez0 b;

    public /* synthetic */ xy0(ez0 ez0Var, byte b) {
        this.a = b;
        this.b = ez0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ez0 ez0Var = this.b;
        switch (b) {
            case 0:
                ez0Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ez0Var.invalidate();
                break;
            case 1:
                ez0Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            default:
                ez0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ez0Var.invalidate();
                break;
        }
    }
}
