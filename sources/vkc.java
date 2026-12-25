// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class vkc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xkc b;

    public /* synthetic */ vkc(xkc xkcVar, byte b) {
        this.a = b;
        this.b = xkcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xkc xkcVar = this.b;
        switch (b) {
            case 0:
                xkcVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xkcVar.h();
                xkcVar.g();
                break;
            default:
                xkcVar.P = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                xkcVar.h.invalidate();
                break;
        }
    }
}
