// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yl1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;
    public final /* synthetic */ pl1 c;

    public /* synthetic */ yl1(ku1 ku1Var, pl1 pl1Var, byte b) {
        this.a = b;
        this.b = ku1Var;
        this.c = pl1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pl1 pl1Var = this.c;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ku1Var.ja = pm.M(30.0f) * floatValue;
                ku1Var.W7();
                pl1Var.setAlpha(floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ku1Var.ja = pm.M(30.0f) * floatValue2;
                ku1Var.W7();
                ku1Var.Y7();
                pl1Var.setAlpha(floatValue2);
                break;
        }
    }
}
