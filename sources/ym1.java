// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ym1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ pm1 c;

    public /* synthetic */ ym1(yv1 yv1Var, pm1 pm1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = pm1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pm1 pm1Var = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv1Var.ja = nm.M(30.0f) * floatValue;
                yv1Var.W7();
                pm1Var.setAlpha(floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv1Var.ja = nm.M(30.0f) * floatValue2;
                yv1Var.W7();
                yv1Var.Y7();
                pm1Var.setAlpha(floatValue2);
                break;
        }
    }
}
