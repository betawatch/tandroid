// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y5c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l6c b;

    public /* synthetic */ y5c(l6c l6cVar, byte b) {
        this.a = b;
        this.b = l6cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l6c l6cVar = this.b;
        switch (b) {
            case 0:
                l6cVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l6cVar.a0 = floatValue;
                nub nubVar = l6cVar.S;
                nubVar.setVisibility(floatValue > 0.0f ? 0 : 8);
                nubVar.setAlpha(floatValue);
                nubVar.setTranslationY((1.0f - floatValue) * (-ol.M(8.0f)));
                l6cVar.b(floatValue);
                int M = ol.M(100.0f) + ol.m + ((int) (ol.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) l6cVar.r.getLayoutParams()).topMargin = M;
                View view = l6cVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                l6cVar.h.requestLayout();
                break;
            default:
                l6cVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
