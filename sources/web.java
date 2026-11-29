// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class web implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zeb b;

    public /* synthetic */ web(zeb zebVar, byte b) {
        this.a = b;
        this.b = zebVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zeb zebVar = this.b;
        switch (b) {
            case 0:
                lfb lfbVar = zebVar.y0;
                lfbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lfbVar.V();
                break;
            default:
                lfb lfbVar2 = zebVar.y0;
                lfbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lfbVar2.V();
                break;
        }
    }
}
