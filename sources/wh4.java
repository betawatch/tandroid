// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ di4 b;

    public /* synthetic */ wh4(di4 di4Var, byte b) {
        this.a = b;
        this.b = di4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        di4 di4Var = this.b;
        switch (b) {
            case 0:
                di4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                di4Var.invalidate();
                break;
            default:
                di4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                di4Var.invalidate();
                break;
        }
    }
}
