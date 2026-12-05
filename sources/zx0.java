// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zx0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ly0 b;

    public /* synthetic */ zx0(ly0 ly0Var, byte b) {
        this.a = b;
        this.b = ly0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ly0 ly0Var = this.b;
        switch (b) {
            case 0:
                ly0Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cy0 cy0Var = ly0Var.c;
                if (cy0Var != null) {
                    cy0Var.invalidate();
                    break;
                }
                break;
            case 1:
                ly0Var.b0();
                break;
            case 2:
                ly0Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cy0 cy0Var2 = ly0Var.c;
                if (cy0Var2 != null) {
                    cy0Var2.invalidate();
                    break;
                }
                break;
            case 3:
                ly0Var.b0();
                break;
            case 4:
                ly0Var.b0();
                break;
            case 5:
                ly0Var.b0();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ly0Var.s0(ly0Var.X.intValue(), intValue, intValue);
                break;
        }
    }
}
