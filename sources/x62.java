// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x62 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b72 b;

    public /* synthetic */ x62(b72 b72Var, byte b) {
        this.a = b;
        this.b = b72Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        b72 b72Var = this.b;
        switch (b) {
            case 0:
                b72Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b72Var.invalidate();
                break;
            default:
                b72Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b72Var.invalidate();
                break;
        }
    }
}
