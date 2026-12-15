// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v49 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a59 b;

    public /* synthetic */ v49(a59 a59Var, byte b) {
        this.a = b;
        this.b = a59Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        a59 a59Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a59Var.R = floatValue;
                a59Var.r.setUseGyroscope(floatValue);
                break;
            default:
                a59Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a59Var.e();
                break;
        }
    }
}
