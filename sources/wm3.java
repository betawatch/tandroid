// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wm3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ym3 b;

    public /* synthetic */ wm3(ym3 ym3Var, byte b) {
        this.a = b;
        this.b = ym3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ym3 ym3Var = this.b;
        switch (b) {
            case 0:
                ym3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ym3Var.requestLayout();
                tv2 tv2Var = ym3Var.c;
                if (tv2Var != null) {
                    tv2Var.accept(Float.valueOf(ym3Var.a));
                    break;
                }
                break;
            default:
                ym3Var.getClass();
                ym3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ym3Var.requestLayout();
                tv2 tv2Var2 = ym3Var.c;
                if (tv2Var2 != null) {
                    tv2Var2.accept(Float.valueOf(ym3Var.a));
                    break;
                }
                break;
        }
    }
}
