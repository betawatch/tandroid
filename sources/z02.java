// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z02 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w22 b;

    public /* synthetic */ z02(w22 w22Var, byte b) {
        this.a = b;
        this.b = w22Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 0:
                w22Var.M1.invalidate();
                break;
            case 1:
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                w22Var.G();
                w22Var.b.invalidate();
                break;
            case 2:
                w22Var.z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w22Var.F(w22Var.o3.a);
                break;
            case 3:
                w22Var.w1();
                break;
            default:
                w22Var.w1();
                break;
        }
    }
}
