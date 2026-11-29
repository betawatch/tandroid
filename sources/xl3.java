// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xl3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zl3 b;

    public /* synthetic */ xl3(zl3 zl3Var, byte b) {
        this.a = b;
        this.b = zl3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zl3 zl3Var = this.b;
        switch (b) {
            case 0:
                zl3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zl3Var.requestLayout();
                uu2 uu2Var = zl3Var.c;
                if (uu2Var != null) {
                    uu2Var.accept(Float.valueOf(zl3Var.a));
                    break;
                }
                break;
            default:
                zl3Var.getClass();
                zl3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zl3Var.requestLayout();
                uu2 uu2Var2 = zl3Var.c;
                if (uu2Var2 != null) {
                    uu2Var2.accept(Float.valueOf(zl3Var.a));
                    break;
                }
                break;
        }
    }
}
