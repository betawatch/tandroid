// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vq3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xq3 b;

    public /* synthetic */ vq3(xq3 xq3Var, byte b) {
        this.a = b;
        this.b = xq3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xq3 xq3Var = this.b;
        switch (b) {
            case 0:
                xq3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xq3Var.requestLayout();
                gy2 gy2Var = xq3Var.c;
                if (gy2Var != null) {
                    gy2Var.accept(Float.valueOf(xq3Var.a));
                    break;
                }
                break;
            default:
                xq3Var.getClass();
                xq3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xq3Var.requestLayout();
                gy2 gy2Var2 = xq3Var.c;
                if (gy2Var2 != null) {
                    gy2Var2.accept(Float.valueOf(xq3Var.a));
                    break;
                }
                break;
        }
    }
}
