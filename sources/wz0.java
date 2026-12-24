// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wz0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i01 b;

    public /* synthetic */ wz0(i01 i01Var, byte b) {
        this.a = b;
        this.b = i01Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        i01 i01Var = this.b;
        switch (b) {
            case 0:
                i01Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zz0 zz0Var = i01Var.c;
                if (zz0Var != null) {
                    zz0Var.invalidate();
                    break;
                }
                break;
            case 1:
                i01Var.b0();
                break;
            case 2:
                i01Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zz0 zz0Var2 = i01Var.c;
                if (zz0Var2 != null) {
                    zz0Var2.invalidate();
                    break;
                }
                break;
            case 3:
                i01Var.b0();
                break;
            case 4:
                i01Var.b0();
                break;
            case 5:
                i01Var.b0();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                i01Var.s0(i01Var.a0.intValue(), intValue, intValue);
                break;
        }
    }
}
