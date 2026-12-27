// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zz0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b01 b;

    public /* synthetic */ zz0(b01 b01Var, byte b) {
        this.a = b;
        this.b = b01Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        b01 b01Var = this.b;
        switch (b) {
            case 0:
                d01 d01Var = b01Var.K;
                d01Var.b.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                d01Var.b0();
                d01Var.k0(d01Var.b.getTranslationY());
                b01Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b01Var.H = floatValue;
                d01 d01Var2 = b01Var.K;
                d01Var2.b.setTranslationX(floatValue);
                d01Var2.c.invalidate();
                break;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b01Var.H = floatValue2;
                d01 d01Var3 = b01Var.K;
                d01Var3.b.setTranslationX(floatValue2);
                d01Var3.c.invalidate();
                break;
            case 3:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d01 d01Var4 = b01Var.K;
                d01Var4.b0.setAlpha(d01Var4.q0 ? (int) (d01Var4.r0 * floatValue3) : 0);
                break;
            default:
                d01 d01Var5 = b01Var.K;
                uz0 uz0Var = d01Var5.c;
                if (uz0Var != null) {
                    uz0Var.invalidate();
                }
                d01Var5.b0();
                break;
        }
    }
}
