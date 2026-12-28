// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zp8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iq8 b;

    public /* synthetic */ zp8(iq8 iq8Var, byte b) {
        this.a = b;
        this.b = iq8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        iq8 iq8Var = this.b;
        switch (b) {
            case 0:
                iq8Var.V.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                iq8Var.V.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
