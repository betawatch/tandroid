// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ww0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xx0 b;

    public /* synthetic */ ww0(xx0 xx0Var, byte b) {
        this.a = b;
        this.b = xx0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xx0 xx0Var = this.b;
        switch (b) {
            case 0:
                xx0Var.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xx0Var.i();
                break;
            default:
                xx0Var.I.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
