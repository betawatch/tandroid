// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xyb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zyb b;

    public /* synthetic */ xyb(zyb zybVar, byte b) {
        this.a = b;
        this.b = zybVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zyb zybVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zybVar.a.setStyleMorphProgress(floatValue);
                zybVar.x = floatValue;
                zybVar.requestLayout();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zybVar.s = floatValue2;
                zybVar.x = floatValue2;
                zybVar.requestLayout();
                zybVar.invalidate();
                break;
        }
    }
}
