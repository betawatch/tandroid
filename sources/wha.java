// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wha implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zha b;

    public /* synthetic */ wha(zha zhaVar, byte b) {
        this.a = b;
        this.b = zhaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zha zhaVar = this.b;
        switch (b) {
            case 0:
                zhaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zhaVar.a0.l0.invalidate();
                break;
            case 1:
                zhaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zhaVar.a0.l0.invalidate();
                break;
            default:
                zhaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zhaVar.a0.l0.invalidate();
                break;
        }
    }
}
