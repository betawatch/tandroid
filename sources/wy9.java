// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wy9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kz9 b;

    public /* synthetic */ wy9(kz9 kz9Var, byte b) {
        this.a = b;
        this.b = kz9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kz9 kz9Var = this.b;
        switch (b) {
            case 0:
                kz9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                kz9Var.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mta mtaVar = kz9Var.I;
                if (mtaVar.getTitleTextView() != null) {
                    mtaVar.getTitleTextView().invalidate();
                    break;
                }
                break;
            case 2:
                kz9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                kz9Var.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kz9Var.f.requestLayout();
                break;
        }
    }
}
