// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zm1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw1 b;
    public final /* synthetic */ pm1 c;

    public /* synthetic */ zm1(kw1 kw1Var, pm1 pm1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
        this.c = pm1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pm1 pm1Var = this.c;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kw1Var.Z9 = bm.M(30.0f) * floatValue;
                kw1Var.N7();
                pm1Var.setAlpha(floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kw1Var.Z9 = bm.M(30.0f) * floatValue2;
                kw1Var.N7();
                kw1Var.P7();
                pm1Var.setAlpha(floatValue2);
                break;
        }
    }
}
