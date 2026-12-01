// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class yb2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ cc2 c;
    public final /* synthetic */ View d;

    public /* synthetic */ yb2(cc2 cc2Var, View view, float f, byte b) {
        this.a = b;
        this.c = cc2Var;
        this.d = view;
        this.b = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        View view = this.d;
        cc2 cc2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight = cc2Var.G.getMeasuredHeight();
                ov1 ov1Var = cc2Var.F;
                pq0 pq0Var = (pq0) view;
                float measuredHeight2 = ((((measuredHeight - ov1Var.R9) - ov1Var.ab) / 2.0f) - (pq0Var.getMeasuredHeight() / 2.0f)) + ov1Var.R9;
                pq0Var.setTranslationY(((((float) pq0Var.getTop()) > measuredHeight2 ? measuredHeight2 - pq0Var.getTop() : 0.0f) * floatValue) + ((1.0f - floatValue) * f));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight3 = cc2Var.G.getMeasuredHeight();
                ov1 ov1Var2 = cc2Var.F;
                lgc lgcVar = (lgc) view;
                float measuredHeight4 = ((((measuredHeight3 - ov1Var2.R9) - ov1Var2.ab) / 2.0f) - (lgcVar.getMeasuredHeight() / 2.0f)) + ov1Var2.R9;
                lgcVar.setTranslationY(((((float) lgcVar.getTop()) > measuredHeight4 ? measuredHeight4 - lgcVar.getTop() : 0.0f) * floatValue2) + ((1.0f - floatValue2) * f));
                break;
        }
    }
}
