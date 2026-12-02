// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x29 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z29 b;

    public /* synthetic */ x29(z29 z29Var, byte b) {
        this.a = b;
        this.b = z29Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z29 z29Var = this.b;
        switch (b) {
            case 0:
                z29Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3 tg3Var = z29Var.H;
                if (tg3Var != null) {
                    tg3Var.invalidate();
                    break;
                }
                break;
            case 1:
                z29Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3 tg3Var2 = z29Var.H;
                if (tg3Var2 != null) {
                    tg3Var2.invalidate();
                    break;
                }
                break;
            case 2:
                z29Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3 tg3Var3 = z29Var.H;
                if (tg3Var3 != null) {
                    tg3Var3.invalidate();
                    break;
                }
                break;
            case 3:
                z29Var.getClass();
                z29Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                tg3 tg3Var4 = z29Var.H;
                if (tg3Var4 != null) {
                    tg3Var4.invalidate();
                    break;
                }
                break;
            case 4:
                z29Var.getClass();
                z29Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z29Var.F = true;
                tg3 tg3Var5 = z29Var.H;
                if (tg3Var5 != null) {
                    tg3Var5.invalidate();
                    break;
                }
                break;
            case 5:
                z29Var.getClass();
                z29Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z29Var.F = false;
                tg3 tg3Var6 = z29Var.H;
                if (tg3Var6 != null) {
                    tg3Var6.invalidate();
                    break;
                }
                break;
            case 6:
                z29Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3 tg3Var7 = z29Var.H;
                if (tg3Var7 != null) {
                    tg3Var7.invalidate();
                }
                dm0 dm0Var = z29Var.I;
                if (dm0Var != null) {
                    dm0Var.invalidate();
                    break;
                }
                break;
            default:
                z29Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3 tg3Var8 = z29Var.H;
                if (tg3Var8 != null) {
                    tg3Var8.invalidate();
                }
                dm0 dm0Var2 = z29Var.I;
                if (dm0Var2 != null) {
                    dm0Var2.invalidate();
                    break;
                }
                break;
        }
    }
}
