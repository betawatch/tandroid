// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w29 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y29 b;

    public /* synthetic */ w29(y29 y29Var, byte b) {
        this.a = b;
        this.b = y29Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y29 y29Var = this.b;
        switch (b) {
            case 0:
                y29Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3 tg3Var = y29Var.H;
                if (tg3Var != null) {
                    tg3Var.invalidate();
                    break;
                }
                break;
            case 1:
                y29Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3 tg3Var2 = y29Var.H;
                if (tg3Var2 != null) {
                    tg3Var2.invalidate();
                    break;
                }
                break;
            case 2:
                y29Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3 tg3Var3 = y29Var.H;
                if (tg3Var3 != null) {
                    tg3Var3.invalidate();
                    break;
                }
                break;
            case 3:
                y29Var.getClass();
                y29Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                tg3 tg3Var4 = y29Var.H;
                if (tg3Var4 != null) {
                    tg3Var4.invalidate();
                    break;
                }
                break;
            case 4:
                y29Var.getClass();
                y29Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y29Var.F = true;
                tg3 tg3Var5 = y29Var.H;
                if (tg3Var5 != null) {
                    tg3Var5.invalidate();
                    break;
                }
                break;
            case 5:
                y29Var.getClass();
                y29Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y29Var.F = false;
                tg3 tg3Var6 = y29Var.H;
                if (tg3Var6 != null) {
                    tg3Var6.invalidate();
                    break;
                }
                break;
            case 6:
                y29Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3 tg3Var7 = y29Var.H;
                if (tg3Var7 != null) {
                    tg3Var7.invalidate();
                }
                dm0 dm0Var = y29Var.I;
                if (dm0Var != null) {
                    dm0Var.invalidate();
                    break;
                }
                break;
            default:
                y29Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3 tg3Var8 = y29Var.H;
                if (tg3Var8 != null) {
                    tg3Var8.invalidate();
                }
                dm0 dm0Var2 = y29Var.I;
                if (dm0Var2 != null) {
                    dm0Var2.invalidate();
                    break;
                }
                break;
        }
    }
}
