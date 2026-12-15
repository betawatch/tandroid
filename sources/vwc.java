// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vwc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wwc b;

    public /* synthetic */ vwc(wwc wwcVar, byte b) {
        this.a = b;
        this.b = wwcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wwc wwcVar = this.b;
        switch (b) {
            case 0:
                wwcVar.getClass();
                wwcVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wwcVar.a(wwcVar.S, wwcVar.T);
                break;
            default:
                wwcVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wwcVar.invalidate();
                break;
        }
    }
}
