// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xqc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zqc b;

    public /* synthetic */ xqc(zqc zqcVar, byte b) {
        this.a = b;
        this.b = zqcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        byte b2 = 2;
        zqc zqcVar = this.b;
        switch (b) {
            case 0:
                zqcVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zqcVar.k.invalidate();
                if (zqcVar.n > 1.0f && zqcVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(gl.M(12.0f), 0);
                    zqcVar.r = ofInt;
                    ofInt.addUpdateListener(new xqc(zqcVar, b2));
                    zqcVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    zqcVar.r.start();
                    break;
                }
                break;
            case 1:
                zqcVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zqcVar.k.invalidate();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (zqcVar.i <= zqcVar.o / 2) {
                    intValue = -intValue;
                }
                zqcVar.p = intValue;
                zqcVar.k.invalidate();
                break;
        }
    }
}
