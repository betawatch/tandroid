// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xp3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp3 b;

    public /* synthetic */ xp3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                zp3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zp3Var.requestLayout();
                lx2 lx2Var = zp3Var.c;
                if (lx2Var != null) {
                    lx2Var.accept(Float.valueOf(zp3Var.a));
                    break;
                }
                break;
            default:
                zp3Var.getClass();
                zp3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zp3Var.requestLayout();
                lx2 lx2Var2 = zp3Var.c;
                if (lx2Var2 != null) {
                    lx2Var2.accept(Float.valueOf(zp3Var.a));
                    break;
                }
                break;
        }
    }
}
