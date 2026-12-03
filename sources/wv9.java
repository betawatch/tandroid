// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wv9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nw9 b;

    public /* synthetic */ wv9(nw9 nw9Var, byte b) {
        this.a = b;
        this.b = nw9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nw9 nw9Var = this.b;
        switch (b) {
            case 0:
                nw9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                nw9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                nw9Var.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nw9Var.f.requestLayout();
                break;
            default:
                nw9Var.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ara araVar = nw9Var.F;
                if (araVar.getTitleTextView() != null) {
                    araVar.getTitleTextView().invalidate();
                    break;
                }
                break;
        }
    }
}
