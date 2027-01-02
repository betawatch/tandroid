// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zl9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cm9 b;

    public /* synthetic */ zl9(cm9 cm9Var, byte b) {
        this.a = b;
        this.b = cm9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cm9 cm9Var = this.b;
        switch (b) {
            case 0:
                cm9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cm9Var.g();
                break;
            default:
                cm9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cm9Var.g();
                break;
        }
    }
}
