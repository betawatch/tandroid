// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class w7f implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y7f b;

    public /* synthetic */ w7f(y7f y7fVar, byte b) {
        this.a = b;
        this.b = y7fVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y7f y7fVar = this.b;
        switch (b) {
            case 0:
                y7fVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y7fVar.h();
                y7fVar.g();
                break;
            default:
                y7fVar.P = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                y7fVar.h.invalidate();
                break;
        }
    }
}
