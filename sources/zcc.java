// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zcc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ldc b;

    public /* synthetic */ zcc(ldc ldcVar, byte b) {
        this.a = b;
        this.b = ldcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ldc ldcVar = this.b;
        switch (b) {
            case 0:
                ldcVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ldcVar.a0 = floatValue;
                f1c f1cVar = ldcVar.S;
                f1cVar.setVisibility(floatValue > 0.0f ? 0 : 8);
                f1cVar.setAlpha(floatValue);
                f1cVar.setTranslationY((1.0f - floatValue) * (-bm.M(8.0f)));
                ldcVar.b(floatValue);
                int M = bm.M(100.0f) + bm.m + ((int) (bm.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) ldcVar.r.getLayoutParams()).topMargin = M;
                View view = ldcVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                ldcVar.h.requestLayout();
                break;
            default:
                ldcVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
