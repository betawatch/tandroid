// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w22 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s42 b;

    public /* synthetic */ w22(s42 s42Var, byte b) {
        this.a = b;
        this.b = s42Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        s42 s42Var = this.b;
        switch (b) {
            case 0:
                s42Var.P1.invalidate();
                break;
            case 1:
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                s42Var.F();
                s42Var.b.invalidate();
                break;
            case 2:
                s42Var.C3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s42Var.E(s42Var.r3.a);
                break;
            case 3:
                s42Var.w1();
                break;
            default:
                s42Var.w1();
                break;
        }
    }
}
