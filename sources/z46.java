// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class z46 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c56 b;
    public final /* synthetic */ b56 c;

    public /* synthetic */ z46(c56 c56Var, b56 b56Var, byte b) {
        this.a = b;
        this.b = c56Var;
        this.c = b56Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        b56 b56Var = this.c;
        c56 c56Var = this.b;
        switch (b) {
            case 0:
                b56Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c56Var.invalidate();
                break;
            default:
                c56Var.getClass();
                b56Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c56Var.invalidate();
                break;
        }
    }
}
