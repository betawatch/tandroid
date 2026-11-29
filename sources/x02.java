// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x02 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o22 b;

    public /* synthetic */ x02(o22 o22Var, byte b) {
        this.a = b;
        this.b = o22Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o22 o22Var = this.b;
        switch (b) {
            case 0:
                o22Var.M1();
                break;
            case 1:
                o22Var.A2.invalidate();
                break;
            case 2:
                g22 g22Var = o22Var.v2;
                i52 i52Var = o22Var.q2;
                if (g22Var == i52Var && i52Var != null) {
                    i52Var.invalidate();
                    break;
                }
                break;
            case 3:
                o22Var.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dy0 dy0Var = o22Var.c;
                if (dy0Var != null) {
                    dy0Var.invalidate();
                    break;
                }
                break;
            case 4:
                o22Var.v1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                o22Var.M1();
                break;
        }
    }
}
