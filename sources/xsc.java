// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xsc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zsc b;

    public /* synthetic */ xsc(zsc zscVar, byte b) {
        this.a = b;
        this.b = zscVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zsc zscVar = this.b;
        switch (b) {
            case 0:
                zscVar.getClass();
                zscVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zscVar.invalidate();
                zscVar.U.c();
                break;
            case 1:
                zscVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zscVar.invalidate();
                zscVar.U.c();
                break;
            case 2:
                zscVar.getClass();
                zscVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zscVar.invalidate();
                zscVar.U.c();
                break;
            case 3:
                zscVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zscVar.invalidate();
                break;
            case 4:
                zscVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zscVar.invalidate();
                break;
            default:
                zscVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zscVar.invalidate();
                break;
        }
    }
}
