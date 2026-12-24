// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vf9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf9 b;

    public /* synthetic */ vf9(xf9 xf9Var, byte b) {
        this.a = b;
        this.b = xf9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xf9 xf9Var = this.b;
        switch (b) {
            case 0:
                xf9Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cm3 cm3Var = xf9Var.H;
                if (cm3Var != null) {
                    cm3Var.invalidate();
                    break;
                }
                break;
            case 1:
                xf9Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cm3 cm3Var2 = xf9Var.H;
                if (cm3Var2 != null) {
                    cm3Var2.invalidate();
                    break;
                }
                break;
            case 2:
                xf9Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cm3 cm3Var3 = xf9Var.H;
                if (cm3Var3 != null) {
                    cm3Var3.invalidate();
                    break;
                }
                break;
            case 3:
                xf9Var.getClass();
                xf9Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                cm3 cm3Var4 = xf9Var.H;
                if (cm3Var4 != null) {
                    cm3Var4.invalidate();
                    break;
                }
                break;
            case 4:
                xf9Var.getClass();
                xf9Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xf9Var.F = true;
                cm3 cm3Var5 = xf9Var.H;
                if (cm3Var5 != null) {
                    cm3Var5.invalidate();
                    break;
                }
                break;
            case 5:
                xf9Var.getClass();
                xf9Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xf9Var.F = false;
                cm3 cm3Var6 = xf9Var.H;
                if (cm3Var6 != null) {
                    cm3Var6.invalidate();
                    break;
                }
                break;
            case 6:
                xf9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cm3 cm3Var7 = xf9Var.H;
                if (cm3Var7 != null) {
                    cm3Var7.invalidate();
                }
                so0 so0Var = xf9Var.I;
                if (so0Var != null) {
                    so0Var.invalidate();
                    break;
                }
                break;
            default:
                xf9Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cm3 cm3Var8 = xf9Var.H;
                if (cm3Var8 != null) {
                    cm3Var8.invalidate();
                }
                so0 so0Var2 = xf9Var.I;
                if (so0Var2 != null) {
                    so0Var2.invalidate();
                    break;
                }
                break;
        }
    }
}
