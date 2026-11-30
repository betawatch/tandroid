// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xs9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ot9 b;

    public /* synthetic */ xs9(ot9 ot9Var, byte b) {
        this.a = b;
        this.b = ot9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ot9 ot9Var = this.b;
        switch (b) {
            case 0:
                ot9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                ot9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                ot9Var.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ot9Var.f.requestLayout();
                break;
            default:
                ot9Var.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vna vnaVar = ot9Var.F;
                if (vnaVar.getTitleTextView() != null) {
                    vnaVar.getTitleTextView().invalidate();
                    break;
                }
                break;
        }
    }
}
