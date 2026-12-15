// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zyb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bzb b;

    public /* synthetic */ zyb(bzb bzbVar, byte b) {
        this.a = b;
        this.b = bzbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bzb bzbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bzbVar.a.setStyleMorphProgress(floatValue);
                bzbVar.x = floatValue;
                bzbVar.requestLayout();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bzbVar.s = floatValue2;
                bzbVar.x = floatValue2;
                bzbVar.requestLayout();
                bzbVar.invalidate();
                break;
        }
    }
}
