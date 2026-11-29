// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vja implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uka b;
    public final /* synthetic */ zla c;

    public /* synthetic */ vja(zla zlaVar, uka ukaVar, byte b) {
        this.a = b;
        this.c = zlaVar;
        this.b = ukaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uka ukaVar = this.b;
        zla zlaVar = this.c;
        switch (b) {
            case 0:
                zlaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ukaVar.h.invalidate();
                break;
            default:
                zlaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ukaVar.h.invalidate();
                break;
        }
    }
}
