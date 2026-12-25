// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class w7c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y7c b;

    public /* synthetic */ w7c(y7c y7cVar, byte b) {
        this.a = b;
        this.b = y7cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y7c y7cVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y7cVar.a.setStyleMorphProgress(floatValue);
                y7cVar.x = floatValue;
                y7cVar.requestLayout();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y7cVar.s = floatValue2;
                y7cVar.x = floatValue2;
                y7cVar.requestLayout();
                y7cVar.invalidate();
                break;
        }
    }
}
