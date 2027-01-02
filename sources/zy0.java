// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zy0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hz0 b;

    public /* synthetic */ zy0(hz0 hz0Var, byte b) {
        this.a = b;
        this.b = hz0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hz0 hz0Var = this.b;
        switch (b) {
            case 0:
                hz0Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hz0Var.invalidate();
                break;
            case 1:
                hz0Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            default:
                hz0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hz0Var.invalidate();
                break;
        }
    }
}
