// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vu1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sj7 b;

    public /* synthetic */ vu1(sj7 sj7Var, byte b) {
        this.a = b;
        this.b = sj7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sj7 sj7Var = this.b;
        switch (b) {
            case 0:
                sj7Var.q(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                sj7Var.q(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                sj7Var.q(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
