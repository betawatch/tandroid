// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yqd implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ard b;

    public /* synthetic */ yqd(ard ardVar, byte b) {
        this.a = b;
        this.b = ardVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ard ardVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ardVar.a.setStyleMorphProgress(floatValue);
                ardVar.x = floatValue;
                ardVar.requestLayout();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ardVar.s = floatValue2;
                ardVar.x = floatValue2;
                ardVar.requestLayout();
                ardVar.invalidate();
                break;
        }
    }
}
