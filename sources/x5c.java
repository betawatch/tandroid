// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x5c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k6c b;

    public /* synthetic */ x5c(k6c k6cVar, byte b) {
        this.a = b;
        this.b = k6cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k6c k6cVar = this.b;
        switch (b) {
            case 0:
                k6cVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k6cVar.a0 = floatValue;
                mub mubVar = k6cVar.S;
                mubVar.setVisibility(floatValue > 0.0f ? 0 : 8);
                mubVar.setAlpha(floatValue);
                mubVar.setTranslationY((1.0f - floatValue) * (-ol.M(8.0f)));
                k6cVar.b(floatValue);
                int M = ol.M(100.0f) + ol.m + ((int) (ol.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) k6cVar.r.getLayoutParams()).topMargin = M;
                View view = k6cVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                k6cVar.h.requestLayout();
                break;
            default:
                k6cVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
