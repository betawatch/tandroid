// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class wf0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zf0 b;

    public /* synthetic */ wf0(zf0 zf0Var, byte b) {
        this.a = b;
        this.b = zf0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zf0 zf0Var = this.b;
        switch (b) {
            case 0:
                zf0Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zf0Var.I = true;
                zf0Var.invalidate();
                break;
            case 1:
                zf0Var.l0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zf0Var.I = true;
                zf0Var.invalidate();
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zf0Var.w0 = floatValue;
                zf0Var.u0.setAlpha(floatValue);
                zf0Var.invalidate();
                break;
        }
    }
}
