// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w76 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z76 b;
    public final /* synthetic */ y76 c;

    public /* synthetic */ w76(z76 z76Var, y76 y76Var, byte b) {
        this.a = b;
        this.b = z76Var;
        this.c = y76Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y76 y76Var = this.c;
        z76 z76Var = this.b;
        switch (b) {
            case 0:
                y76Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z76Var.invalidate();
                break;
            default:
                z76Var.getClass();
                y76Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z76Var.invalidate();
                break;
        }
    }
}
