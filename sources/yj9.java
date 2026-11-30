// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yj9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nk9 b;

    public /* synthetic */ yj9(nk9 nk9Var, byte b) {
        this.a = b;
        this.b = nk9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nk9 nk9Var = this.b;
        switch (b) {
            case 0:
                nk9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nk9Var.z0();
                nk9Var.Q.setTranslationX(hl.V1(nk9Var.J, nk9Var.H[0] - nk9Var.I[0], 0));
                nk9Var.Q.setTranslationY(hl.V1(nk9Var.J, nk9Var.H[1] - nk9Var.I[1], 0));
                nk9Var.P.invalidate();
                break;
            default:
                nk9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nk9Var.b0();
                break;
        }
    }
}
