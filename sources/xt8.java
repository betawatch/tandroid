// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xt8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bu8 b;

    public /* synthetic */ xt8(bu8 bu8Var, byte b) {
        this.a = b;
        this.b = bu8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bu8 bu8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bu8Var.E2.getLayoutParams().height = bm.X1(floatValue, bu8Var.F2[0].getHeight(), bu8Var.F2[1].getHeight());
                bu8Var.E2.requestLayout();
                break;
            default:
                bu8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bu8Var.c.invalidate();
                break;
        }
    }
}
