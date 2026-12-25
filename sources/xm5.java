// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xm5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bn5 b;

    public /* synthetic */ xm5(bn5 bn5Var, byte b) {
        this.a = b;
        this.b = bn5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bn5 bn5Var = this.b;
        switch (b) {
            case 0:
                bn5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bn5Var.i();
                zm5 zm5Var = bn5Var.a;
                if (zm5Var.getParent() != null) {
                    bn5Var.n.updateViewLayout(zm5Var, bn5Var.s);
                    break;
                }
                break;
            default:
                bn5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zm5 zm5Var2 = bn5Var.a;
                if (zm5Var2.getParent() != null) {
                    bn5Var.n.updateViewLayout(zm5Var2, bn5Var.s);
                    break;
                }
                break;
        }
    }
}
