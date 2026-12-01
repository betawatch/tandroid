// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ygb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bhb b;

    public /* synthetic */ ygb(bhb bhbVar, byte b) {
        this.a = b;
        this.b = bhbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bhb bhbVar = this.b;
        switch (b) {
            case 0:
                nhb nhbVar = bhbVar.y0;
                nhbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nhbVar.V();
                break;
            default:
                nhb nhbVar2 = bhbVar.y0;
                nhbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nhbVar2.V();
                break;
        }
    }
}
