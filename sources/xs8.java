// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xs8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bt8 b;

    public /* synthetic */ xs8(bt8 bt8Var, byte b) {
        this.a = b;
        this.b = bt8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bt8 bt8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bt8Var.E2.getLayoutParams().height = am.X1(floatValue, bt8Var.F2[0].getHeight(), bt8Var.F2[1].getHeight());
                bt8Var.E2.requestLayout();
                break;
            default:
                bt8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bt8Var.c.invalidate();
                break;
        }
    }
}
