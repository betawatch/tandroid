// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wsc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ysc b;

    public /* synthetic */ wsc(ysc yscVar, byte b) {
        this.a = b;
        this.b = yscVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ysc yscVar = this.b;
        switch (b) {
            case 0:
                yscVar.getClass();
                yscVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yscVar.invalidate();
                yscVar.U.c();
                break;
            case 1:
                yscVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yscVar.invalidate();
                yscVar.U.c();
                break;
            case 2:
                yscVar.getClass();
                yscVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yscVar.invalidate();
                yscVar.U.c();
                break;
            case 3:
                yscVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yscVar.invalidate();
                break;
            case 4:
                yscVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yscVar.invalidate();
                break;
            default:
                yscVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yscVar.invalidate();
                break;
        }
    }
}
