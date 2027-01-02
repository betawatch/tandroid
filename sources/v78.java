// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class v78 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f98 b;

    public /* synthetic */ v78(f98 f98Var, byte b) {
        this.a = b;
        this.b = f98Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        f98 f98Var = this.b;
        switch (b) {
            case 0:
                f98Var.l2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f98Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f98Var.X2 = floatValue;
                f98Var.V2.setTransitionProgress(floatValue);
                break;
            default:
                f98Var.x0(valueAnimator);
                break;
        }
    }
}
