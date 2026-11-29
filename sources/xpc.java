// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xpc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zpc b;

    public /* synthetic */ xpc(zpc zpcVar, byte b) {
        this.a = b;
        this.b = zpcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zpc zpcVar = this.b;
        switch (b) {
            case 0:
                zpcVar.getClass();
                zpcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zpcVar.invalidate();
                zpcVar.U.c();
                break;
            case 1:
                zpcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zpcVar.invalidate();
                zpcVar.U.c();
                break;
            case 2:
                zpcVar.getClass();
                zpcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zpcVar.invalidate();
                zpcVar.U.c();
                break;
            case 3:
                zpcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zpcVar.invalidate();
                break;
            case 4:
                zpcVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zpcVar.invalidate();
                break;
            default:
                zpcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zpcVar.invalidate();
                break;
        }
    }
}
