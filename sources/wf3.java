// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg3 b;

    public /* synthetic */ wf3(fg3 fg3Var, byte b) {
        this.a = b;
        this.b = fg3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fg3 fg3Var = this.b;
        switch (b) {
            case 0:
                fg3Var.Z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fg3Var.invalidate();
                break;
            case 1:
                fg3Var.a4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fg3Var.invalidate();
                break;
            default:
                fg3Var.C4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fg3Var.invalidate();
                break;
        }
    }
}
