// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xy0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jz0 b;

    public /* synthetic */ xy0(jz0 jz0Var, byte b) {
        this.a = b;
        this.b = jz0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jz0 jz0Var = this.b;
        switch (b) {
            case 0:
                jz0Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                az0 az0Var = jz0Var.c;
                if (az0Var != null) {
                    az0Var.invalidate();
                    break;
                }
                break;
            case 1:
                jz0Var.a0();
                break;
            case 2:
                jz0Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                az0 az0Var2 = jz0Var.c;
                if (az0Var2 != null) {
                    az0Var2.invalidate();
                    break;
                }
                break;
            case 3:
                jz0Var.a0();
                break;
            case 4:
                jz0Var.a0();
                break;
            case 5:
                jz0Var.a0();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jz0Var.r0(jz0Var.a0.intValue(), intValue, intValue);
                break;
        }
    }
}
