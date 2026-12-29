// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class wlb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zlb b;

    public /* synthetic */ wlb(zlb zlbVar, byte b) {
        this.a = b;
        this.b = zlbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zlb zlbVar = this.b;
        switch (b) {
            case 0:
                lmb lmbVar = zlbVar.m0;
                lmbVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lmbVar.V();
                break;
            default:
                lmb lmbVar2 = zlbVar.m0;
                lmbVar2.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lmbVar2.V();
                break;
        }
    }
}
