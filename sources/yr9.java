// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yr9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bs9 b;

    public /* synthetic */ yr9(bs9 bs9Var, byte b) {
        this.a = b;
        this.b = bs9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bs9 bs9Var = this.b;
        switch (b) {
            case 0:
                bs9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bs9Var.g();
                break;
            default:
                bs9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bs9Var.g();
                break;
        }
    }
}
