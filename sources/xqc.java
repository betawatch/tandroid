// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
        zqc zqcVar = this.b;
        switch (b) {
            case 0:
                zqcVar.getClass();
                zqcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zqcVar.invalidate();
                zqcVar.U.c();
                break;
            case 1:
                zqcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zqcVar.invalidate();
                zqcVar.U.c();
                break;
            case 2:
                zqcVar.getClass();
                zqcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zqcVar.invalidate();
                zqcVar.U.c();
                break;
            case 3:
                zqcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zqcVar.invalidate();
                break;
            case 4:
                zqcVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zqcVar.invalidate();
                break;
            default:
                zqcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zqcVar.invalidate();
                break;
        }
    }
}
