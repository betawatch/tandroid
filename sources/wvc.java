// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wvc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yvc b;

    public /* synthetic */ wvc(yvc yvcVar, byte b) {
        this.a = b;
        this.b = yvcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        byte b2 = 2;
        yvc yvcVar = this.b;
        switch (b) {
            case 0:
                yvcVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yvcVar.k.invalidate();
                if (yvcVar.n > 1.0f && yvcVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(pl.M(12.0f), 0);
                    yvcVar.r = ofInt;
                    ofInt.addUpdateListener(new wvc(yvcVar, b2));
                    yvcVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    yvcVar.r.start();
                    break;
                }
                break;
            case 1:
                yvcVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yvcVar.k.invalidate();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (yvcVar.i <= yvcVar.o / 2) {
                    intValue = -intValue;
                }
                yvcVar.p = intValue;
                yvcVar.k.invalidate();
                break;
        }
    }
}
