// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wue implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yue b;

    public /* synthetic */ wue(yue yueVar, byte b) {
        this.a = b;
        this.b = yueVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        byte b2 = 2;
        yue yueVar = this.b;
        switch (b) {
            case 0:
                yueVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yueVar.k.invalidate();
                if (yueVar.n > 1.0f && yueVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(an.M(12.0f), 0);
                    yueVar.r = ofInt;
                    ofInt.addUpdateListener(new wue(yueVar, b2));
                    yueVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    yueVar.r.start();
                    break;
                }
                break;
            case 1:
                yueVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yueVar.k.invalidate();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (yueVar.i <= yueVar.o / 2) {
                    intValue = -intValue;
                }
                yueVar.p = intValue;
                yueVar.k.invalidate();
                break;
        }
    }
}
