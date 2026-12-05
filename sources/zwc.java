// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zwc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pyc b;

    public /* synthetic */ zwc(pyc pycVar, byte b) {
        this.a = b;
        this.b = pycVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pyc pycVar = this.b;
        switch (b) {
            case 0:
                pycVar.S0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                pycVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pycVar.b1();
                break;
        }
    }
}
