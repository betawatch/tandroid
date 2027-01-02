// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vn4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn4 b;

    public /* synthetic */ vn4(xn4 xn4Var, byte b) {
        this.a = b;
        this.b = xn4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xn4 xn4Var = this.b;
        switch (b) {
            case 0:
                xn4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xn4Var.invalidate();
                break;
            case 1:
                xn4Var.getClass();
                xn4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                xn4Var.invalidate();
                break;
            default:
                xn4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xn4Var.invalidate();
                break;
        }
    }
}
