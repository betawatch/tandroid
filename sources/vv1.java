// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vv1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nl7 b;

    public /* synthetic */ vv1(nl7 nl7Var, byte b) {
        this.a = b;
        this.b = nl7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nl7 nl7Var = this.b;
        switch (b) {
            case 0:
                nl7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                nl7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                nl7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
