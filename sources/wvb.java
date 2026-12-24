// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wvb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zvb b;

    public /* synthetic */ wvb(zvb zvbVar, byte b) {
        this.a = b;
        this.b = zvbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zvb zvbVar = this.b;
        switch (b) {
            case 0:
                lwb lwbVar = zvbVar.m0;
                lwbVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lwbVar.V();
                break;
            default:
                lwb lwbVar2 = zvbVar.m0;
                lwbVar2.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lwbVar2.V();
                break;
        }
    }
}
