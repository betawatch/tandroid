// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xwc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zwc b;

    public /* synthetic */ xwc(zwc zwcVar, byte b) {
        this.a = b;
        this.b = zwcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        byte b2 = 2;
        zwc zwcVar = this.b;
        switch (b) {
            case 0:
                zwcVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zwcVar.k.invalidate();
                if (zwcVar.n > 1.0f && zwcVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(bm.M(12.0f), 0);
                    zwcVar.r = ofInt;
                    ofInt.addUpdateListener(new xwc(zwcVar, b2));
                    zwcVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    zwcVar.r.start();
                    break;
                }
                break;
            case 1:
                zwcVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zwcVar.k.invalidate();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (zwcVar.i <= zwcVar.o / 2) {
                    intValue = -intValue;
                }
                zwcVar.p = intValue;
                zwcVar.k.invalidate();
                break;
        }
    }
}
