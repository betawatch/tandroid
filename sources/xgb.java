// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xgb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ygb b;

    public /* synthetic */ xgb(ygb ygbVar, byte b) {
        this.a = b;
        this.b = ygbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ygb ygbVar = this.b;
        switch (b) {
            case 0:
                ygbVar.b(valueAnimator);
                break;
            default:
                ygbVar.getClass();
                ygbVar.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
