// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yg5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ch5 b;

    public /* synthetic */ yg5(ch5 ch5Var, byte b) {
        this.a = b;
        this.b = ch5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ch5 ch5Var = this.b;
        switch (b) {
            case 0:
                ch5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ch5Var.i();
                ah5 ah5Var = ch5Var.a;
                if (ah5Var.getParent() != null) {
                    ch5Var.n.updateViewLayout(ah5Var, ch5Var.s);
                    break;
                }
                break;
            default:
                ch5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ah5 ah5Var2 = ch5Var.a;
                if (ah5Var2.getParent() != null) {
                    ch5Var.n.updateViewLayout(ah5Var2, ch5Var.s);
                    break;
                }
                break;
        }
    }
}
