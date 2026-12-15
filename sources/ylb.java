// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ylb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bmb b;

    public /* synthetic */ ylb(bmb bmbVar, byte b) {
        this.a = b;
        this.b = bmbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bmb bmbVar = this.b;
        switch (b) {
            case 0:
                nmb nmbVar = bmbVar.j0;
                nmbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nmbVar.V();
                break;
            default:
                nmb nmbVar2 = bmbVar.j0;
                nmbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nmbVar2.V();
                break;
        }
    }
}
