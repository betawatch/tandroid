// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xkc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jlc b;

    public /* synthetic */ xkc(jlc jlcVar, byte b) {
        this.a = b;
        this.b = jlcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jlc jlcVar = this.b;
        switch (b) {
            case 0:
                jlcVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jlcVar.d0 = floatValue;
                b9c b9cVar = jlcVar.V;
                b9cVar.setVisibility(floatValue > 0.0f ? 0 : 8);
                b9cVar.setAlpha(floatValue);
                b9cVar.setTranslationY((1.0f - floatValue) * (-cn.M(8.0f)));
                jlcVar.b(floatValue);
                int M = cn.M(100.0f) + cn.m + ((int) (cn.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) jlcVar.r.getLayoutParams()).topMargin = M;
                View view = jlcVar.I;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                jlcVar.h.requestLayout();
                break;
            default:
                jlcVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
