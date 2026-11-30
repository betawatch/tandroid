// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yrc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ otc b;

    public /* synthetic */ yrc(otc otcVar, byte b) {
        this.a = b;
        this.b = otcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        otc otcVar = this.b;
        switch (b) {
            case 0:
                otcVar.O0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                otcVar.L0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                otcVar.W0();
                break;
        }
    }
}
