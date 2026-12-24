// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class xc2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ bd2 c;
    public final /* synthetic */ View d;

    public /* synthetic */ xc2(bd2 bd2Var, View view, float f, byte b) {
        this.a = b;
        this.c = bd2Var;
        this.d = view;
        this.b = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        View view = this.d;
        bd2 bd2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight = bd2Var.G.getMeasuredHeight();
                zv1 zv1Var = bd2Var.F;
                lr0 lr0Var = (lr0) view;
                float measuredHeight2 = ((((measuredHeight - zv1Var.T9) - zv1Var.fb) / 2.0f) - (lr0Var.getMeasuredHeight() / 2.0f)) + zv1Var.T9;
                lr0Var.setTranslationY(((((float) lr0Var.getTop()) > measuredHeight2 ? measuredHeight2 - lr0Var.getTop() : 0.0f) * floatValue) + ((1.0f - floatValue) * f));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight3 = bd2Var.G.getMeasuredHeight();
                zv1 zv1Var2 = bd2Var.F;
                hoc hocVar = (hoc) view;
                float measuredHeight4 = ((((measuredHeight3 - zv1Var2.T9) - zv1Var2.fb) / 2.0f) - (hocVar.getMeasuredHeight() / 2.0f)) + zv1Var2.T9;
                hocVar.setTranslationY(((((float) hocVar.getTop()) > measuredHeight4 ? measuredHeight4 - hocVar.getTop() : 0.0f) * floatValue2) + ((1.0f - floatValue2) * f));
                break;
        }
    }
}
