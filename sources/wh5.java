// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zh5 b;

    public /* synthetic */ wh5(zh5 zh5Var, byte b) {
        this.a = b;
        this.b = zh5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zh5 zh5Var = this.b;
        switch (b) {
            case 0:
                zh5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zh5Var.invalidate();
                break;
            default:
                zh5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zh5Var.c = floatValue;
                xf5 xf5Var = zh5Var.k0;
                xf5Var.q3.setAlpha(1.0f - floatValue);
                re5 re5Var = xf5Var.D1;
                re5Var.setAlpha((1.0f - xf5Var.P3.c) * (re5Var.getTag() != null ? 1.0f : 0.0f));
                xf5Var.t1(xf5Var.o2);
                zh5Var.j();
                break;
        }
    }
}
