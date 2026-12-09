// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class y39 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d49 b;

    public /* synthetic */ y39(d49 d49Var, byte b) {
        this.a = b;
        this.b = d49Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d49 d49Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d49Var.R = floatValue;
                d49Var.r.setUseGyroscope(floatValue);
                break;
            default:
                d49Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d49Var.e();
                break;
        }
    }
}
