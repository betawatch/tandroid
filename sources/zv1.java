// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zv1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ao7 b;

    public /* synthetic */ zv1(ao7 ao7Var, byte b) {
        this.a = b;
        this.b = ao7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ao7 ao7Var = this.b;
        switch (b) {
            case 0:
                ao7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                ao7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                ao7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
