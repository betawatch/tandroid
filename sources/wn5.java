// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wn5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zn5 b;

    public /* synthetic */ wn5(zn5 zn5Var, byte b) {
        this.a = b;
        this.b = zn5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zn5 zn5Var = this.b;
        switch (b) {
            case 0:
                zn5Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zn5Var.invalidate();
                break;
            default:
                zn5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zn5Var.c = floatValue;
                yl5 yl5Var = zn5Var.n0;
                yl5Var.t3.setAlpha(1.0f - floatValue);
                rk5 rk5Var = yl5Var.G1;
                rk5Var.setAlpha((1.0f - yl5Var.S3.c) * (rk5Var.getTag() != null ? 1.0f : 0.0f));
                yl5Var.u1(yl5Var.r2);
                zn5Var.j();
                break;
        }
    }
}
