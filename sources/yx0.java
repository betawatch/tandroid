// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yx0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ky0 b;

    public /* synthetic */ yx0(ky0 ky0Var, byte b) {
        this.a = b;
        this.b = ky0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ky0 ky0Var = this.b;
        switch (b) {
            case 0:
                ky0Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                by0 by0Var = ky0Var.c;
                if (by0Var != null) {
                    by0Var.invalidate();
                    break;
                }
                break;
            case 1:
                ky0Var.b0();
                break;
            case 2:
                ky0Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                by0 by0Var2 = ky0Var.c;
                if (by0Var2 != null) {
                    by0Var2.invalidate();
                    break;
                }
                break;
            case 3:
                ky0Var.b0();
                break;
            case 4:
                ky0Var.b0();
                break;
            case 5:
                ky0Var.b0();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ky0Var.s0(ky0Var.X.intValue(), intValue, intValue);
                break;
        }
    }
}
