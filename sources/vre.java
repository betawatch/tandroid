// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vre implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xre b;

    public /* synthetic */ vre(xre xreVar, byte b) {
        this.a = b;
        this.b = xreVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xre xreVar = this.b;
        switch (b) {
            case 0:
                xreVar.getClass();
                xreVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                xreVar.invalidate();
                xreVar.a0.c();
                break;
            case 1:
                xreVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xreVar.invalidate();
                xreVar.a0.c();
                break;
            case 2:
                xreVar.getClass();
                xreVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                xreVar.invalidate();
                xreVar.a0.c();
                break;
            case 3:
                xreVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                xreVar.invalidate();
                break;
            case 4:
                xreVar.J = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                xreVar.invalidate();
                break;
            default:
                xreVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                xreVar.invalidate();
                break;
        }
    }
}
