// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class w4a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z4a b;

    public /* synthetic */ w4a(z4a z4aVar, byte b) {
        this.a = b;
        this.b = z4aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z4a z4aVar = this.b;
        switch (b) {
            case 0:
                z4aVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z4aVar.a0.l0.invalidate();
                break;
            case 1:
                z4aVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z4aVar.a0.l0.invalidate();
                break;
            default:
                z4aVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z4aVar.a0.l0.invalidate();
                break;
        }
    }
}
