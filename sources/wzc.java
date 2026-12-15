// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wzc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m1d b;

    public /* synthetic */ wzc(m1d m1dVar, byte b) {
        this.a = b;
        this.b = m1dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        m1d m1dVar = this.b;
        switch (b) {
            case 0:
                m1dVar.T0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                m1dVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m1dVar.c1();
                break;
        }
    }
}
