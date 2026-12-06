// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class zuc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cvc b;

    public /* synthetic */ zuc(cvc cvcVar, byte b) {
        this.a = b;
        this.b = cvcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cvc cvcVar = this.b;
        switch (b) {
            case 0:
                cvcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cvcVar.invalidate();
                break;
            case 1:
                cvcVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                cvcVar.invalidate();
                break;
            case 2:
                cvcVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                cvcVar.invalidate();
                break;
            default:
                cvcVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                cvcVar.invalidate();
                break;
        }
    }
}
