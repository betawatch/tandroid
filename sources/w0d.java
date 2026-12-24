// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w0d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z0d b;

    public /* synthetic */ w0d(z0d z0dVar, byte b) {
        this.a = b;
        this.b = z0dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z0d z0dVar = this.b;
        switch (b) {
            case 0:
                z0dVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z0dVar.invalidate();
                break;
            case 1:
                z0dVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                z0dVar.invalidate();
                break;
            case 2:
                z0dVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                z0dVar.invalidate();
                break;
            default:
                z0dVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                z0dVar.invalidate();
                break;
        }
    }
}
