// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zxc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ozc b;

    public /* synthetic */ zxc(ozc ozcVar, byte b) {
        this.a = b;
        this.b = ozcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ozc ozcVar = this.b;
        switch (b) {
            case 0:
                ozcVar.S0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                ozcVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ozcVar.b1();
                break;
        }
    }
}
