// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wm8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ym8 b;

    public /* synthetic */ wm8(ym8 ym8Var, byte b) {
        this.a = b;
        this.b = ym8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ym8 ym8Var = this.b;
        switch (b) {
            case 0:
                ym8Var.getClass();
                ym8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ym8Var.invalidate();
                break;
            default:
                ym8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ym8Var.invalidate();
                break;
        }
    }
}
