// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wz0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d01 b;

    public /* synthetic */ wz0(d01 d01Var, byte b) {
        this.a = b;
        this.b = d01Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d01 d01Var = this.b;
        switch (b) {
            case 0:
                d01Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d01Var.invalidate();
                break;
            case 1:
                d01Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            default:
                d01Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d01Var.invalidate();
                break;
        }
    }
}
