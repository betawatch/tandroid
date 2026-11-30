// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gh4 b;

    public /* synthetic */ zg4(gh4 gh4Var, byte b) {
        this.a = b;
        this.b = gh4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gh4 gh4Var = this.b;
        switch (b) {
            case 0:
                gh4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gh4Var.invalidate();
                break;
            default:
                gh4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gh4Var.invalidate();
                break;
        }
    }
}
