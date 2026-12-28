// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zy0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bz0 b;

    public /* synthetic */ zy0(bz0 bz0Var, byte b) {
        this.a = b;
        this.b = bz0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bz0 bz0Var = this.b;
        switch (b) {
            case 0:
                dz0 dz0Var = bz0Var.K;
                dz0Var.b.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                dz0Var.c0();
                dz0Var.k0(dz0Var.b.getTranslationY());
                bz0Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bz0Var.H = floatValue;
                dz0 dz0Var2 = bz0Var.K;
                dz0Var2.b.setTranslationX(floatValue);
                dz0Var2.c.invalidate();
                break;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bz0Var.H = floatValue2;
                dz0 dz0Var3 = bz0Var.K;
                dz0Var3.b.setTranslationX(floatValue2);
                dz0Var3.c.invalidate();
                break;
            case 3:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dz0 dz0Var4 = bz0Var.K;
                dz0Var4.b0.setAlpha(dz0Var4.q0 ? (int) (dz0Var4.r0 * floatValue3) : 0);
                break;
            default:
                dz0 dz0Var5 = bz0Var.K;
                uy0 uy0Var = dz0Var5.c;
                if (uy0Var != null) {
                    uy0Var.invalidate();
                }
                dz0Var5.c0();
                break;
        }
    }
}
