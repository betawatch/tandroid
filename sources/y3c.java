// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y3c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l4c b;

    public /* synthetic */ y3c(l4c l4cVar, byte b) {
        this.a = b;
        this.b = l4cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l4c l4cVar = this.b;
        switch (b) {
            case 0:
                l4cVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l4cVar.a0 = floatValue;
                nsb nsbVar = l4cVar.S;
                nsbVar.setVisibility(floatValue > 0.0f ? 0 : 8);
                nsbVar.setAlpha(floatValue);
                nsbVar.setTranslationY((1.0f - floatValue) * (-hl.M(8.0f)));
                l4cVar.b(floatValue);
                int M = hl.M(100.0f) + hl.m + ((int) (hl.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) l4cVar.r.getLayoutParams()).topMargin = M;
                View view = l4cVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                l4cVar.h.requestLayout();
                break;
            default:
                l4cVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
