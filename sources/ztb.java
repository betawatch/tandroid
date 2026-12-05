// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ztb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aub b;

    public /* synthetic */ ztb(aub aubVar, byte b) {
        this.a = b;
        this.b = aubVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        aub aubVar = this.b;
        switch (b) {
            case 0:
                aubVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aubVar.invalidate();
                break;
            case 1:
                aubVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aubVar.invalidate();
                break;
            case 2:
                aubVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aubVar.invalidate();
                break;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aubVar.s = floatValue;
                aubVar.x = (int) ((aubVar.h * floatValue) + 0.0f);
                aubVar.invalidate();
                break;
            default:
                aubVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aubVar.y = aubVar.r + ((int) Math.ceil((aubVar.n - r0) * r4));
                aubVar.invalidate();
                break;
        }
    }
}
