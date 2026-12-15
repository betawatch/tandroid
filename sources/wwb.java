// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wwb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xwb b;

    public /* synthetic */ wwb(xwb xwbVar, byte b) {
        this.a = b;
        this.b = xwbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xwb xwbVar = this.b;
        switch (b) {
            case 0:
                xwbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xwbVar.invalidate();
                break;
            case 1:
                xwbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xwbVar.invalidate();
                break;
            case 2:
                xwbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xwbVar.invalidate();
                break;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xwbVar.s = floatValue;
                xwbVar.x = (int) ((xwbVar.h * floatValue) + 0.0f);
                xwbVar.invalidate();
                break;
            default:
                xwbVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xwbVar.y = xwbVar.r + ((int) Math.ceil((xwbVar.n - r0) * r4));
                xwbVar.invalidate();
                break;
        }
    }
}
