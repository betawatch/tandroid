// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
