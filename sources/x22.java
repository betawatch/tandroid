// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x22 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t42 b;

    public /* synthetic */ x22(t42 t42Var, byte b) {
        this.a = b;
        this.b = t42Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        t42 t42Var = this.b;
        switch (b) {
            case 0:
                t42Var.P1.invalidate();
                break;
            case 1:
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                t42Var.F();
                t42Var.b.invalidate();
                break;
            case 2:
                t42Var.C3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t42Var.E(t42Var.r3.a);
                break;
            case 3:
                t42Var.w1();
                break;
            default:
                t42Var.w1();
                break;
        }
    }
}
