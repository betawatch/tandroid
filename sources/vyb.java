// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vyb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xyb b;

    public /* synthetic */ vyb(xyb xybVar, byte b) {
        this.a = b;
        this.b = xybVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xyb xybVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xybVar.a.setStyleMorphProgress(floatValue);
                xybVar.x = floatValue;
                xybVar.requestLayout();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xybVar.s = floatValue2;
                xybVar.x = floatValue2;
                xybVar.requestLayout();
                xybVar.invalidate();
                break;
        }
    }
}
