// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xv9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ow9 b;

    public /* synthetic */ xv9(ow9 ow9Var, byte b) {
        this.a = b;
        this.b = ow9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ow9 ow9Var = this.b;
        switch (b) {
            case 0:
                ow9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                ow9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                ow9Var.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ow9Var.f.requestLayout();
                break;
            default:
                ow9Var.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bra braVar = ow9Var.F;
                if (braVar.getTitleTextView() != null) {
                    braVar.getTitleTextView().invalidate();
                    break;
                }
                break;
        }
    }
}
