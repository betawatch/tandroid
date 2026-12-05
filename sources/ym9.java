// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ym9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nn9 b;

    public /* synthetic */ ym9(nn9 nn9Var, byte b) {
        this.a = b;
        this.b = nn9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nn9 nn9Var = this.b;
        switch (b) {
            case 0:
                nn9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nn9Var.A0();
                nn9Var.Q.setTranslationX(pl.W1(nn9Var.J, nn9Var.H[0] - nn9Var.I[0], 0));
                nn9Var.Q.setTranslationY(pl.W1(nn9Var.J, nn9Var.H[1] - nn9Var.I[1], 0));
                nn9Var.P.invalidate();
                break;
            default:
                nn9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nn9Var.c0();
                break;
        }
    }
}
