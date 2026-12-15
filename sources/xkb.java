// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class xkb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ulb b;

    public /* synthetic */ xkb(ulb ulbVar, byte b) {
        this.a = b;
        this.b = ulbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ulb ulbVar = this.b;
        switch (b) {
            case 0:
                ulbVar.d1.m();
                break;
            default:
                ulbVar.n0();
                break;
        }
    }
}
