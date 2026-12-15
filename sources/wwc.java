// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wwc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ywc b;

    public /* synthetic */ wwc(ywc ywcVar, byte b) {
        this.a = b;
        this.b = ywcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ywc ywcVar = this.b;
        switch (b) {
            case 0:
                ywcVar.getClass();
                ywcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ywcVar.invalidate();
                ywcVar.U.c();
                break;
            case 1:
                ywcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ywcVar.invalidate();
                ywcVar.U.c();
                break;
            case 2:
                ywcVar.getClass();
                ywcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ywcVar.invalidate();
                ywcVar.U.c();
                break;
            case 3:
                ywcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ywcVar.invalidate();
                break;
            case 4:
                ywcVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ywcVar.invalidate();
                break;
            default:
                ywcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ywcVar.invalidate();
                break;
        }
    }
}
