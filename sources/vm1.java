// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vm1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;

    public /* synthetic */ vm1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.y3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.Yc();
                break;
            case 1:
                zv1Var.ib = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.L7();
                break;
            case 2:
                zv1Var.ib = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.L7();
                break;
            case 3:
                zv1Var.y3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.Yc();
                break;
            default:
                zv1Var.e9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nu1 nu1Var = zv1Var.n1;
                if (nu1Var != null) {
                    nu1Var.invalidate();
                    zv1Var.B0.invalidate();
                    break;
                }
                break;
        }
    }
}
