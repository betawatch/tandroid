// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xwc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ywc b;

    public /* synthetic */ xwc(ywc ywcVar, byte b) {
        this.a = b;
        this.b = ywcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ywc ywcVar = this.b;
        switch (b) {
            case 0:
                ywcVar.getClass();
                ywcVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ywcVar.a(ywcVar.S, ywcVar.T);
                break;
            default:
                ywcVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ywcVar.invalidate();
                break;
        }
    }
}
