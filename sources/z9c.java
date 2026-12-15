// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z9c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lac b;

    public /* synthetic */ z9c(lac lacVar, byte b) {
        this.a = b;
        this.b = lacVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lac lacVar = this.b;
        switch (b) {
            case 0:
                lacVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lacVar.a0 = floatValue;
                lyb lybVar = lacVar.S;
                lybVar.setVisibility(floatValue > 0.0f ? 0 : 8);
                lybVar.setAlpha(floatValue);
                lybVar.setTranslationY((1.0f - floatValue) * (-bm.M(8.0f)));
                lacVar.b(floatValue);
                int M = bm.M(100.0f) + bm.m + ((int) (bm.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) lacVar.r.getLayoutParams()).topMargin = M;
                View view = lacVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                lacVar.h.requestLayout();
                break;
            default:
                lacVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
