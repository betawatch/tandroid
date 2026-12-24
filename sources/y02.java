// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y02 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u22 b;

    public /* synthetic */ y02(u22 u22Var, byte b) {
        this.a = b;
        this.b = u22Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u22 u22Var = this.b;
        switch (b) {
            case 0:
                u22Var.M1.invalidate();
                break;
            case 1:
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                u22Var.G();
                u22Var.b.invalidate();
                break;
            case 2:
                u22Var.z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u22Var.F(u22Var.o3.a);
                break;
            case 3:
                u22Var.w1();
                break;
            default:
                u22Var.w1();
                break;
        }
    }
}
