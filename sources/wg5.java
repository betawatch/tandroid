// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wg5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah5 b;

    public /* synthetic */ wg5(ah5 ah5Var, byte b) {
        this.a = b;
        this.b = ah5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ah5 ah5Var = this.b;
        switch (b) {
            case 0:
                ah5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ah5Var.i();
                yg5 yg5Var = ah5Var.a;
                if (yg5Var.getParent() != null) {
                    ah5Var.n.updateViewLayout(yg5Var, ah5Var.s);
                    break;
                }
                break;
            default:
                ah5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yg5 yg5Var2 = ah5Var.a;
                if (yg5Var2.getParent() != null) {
                    ah5Var.n.updateViewLayout(yg5Var2, ah5Var.s);
                    break;
                }
                break;
        }
    }
}
