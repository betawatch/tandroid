// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vc2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ zc2 c;
    public final /* synthetic */ View d;

    public /* synthetic */ vc2(zc2 zc2Var, View view, float f, byte b) {
        this.a = b;
        this.c = zc2Var;
        this.d = view;
        this.b = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        View view = this.d;
        zc2 zc2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight = zc2Var.G.getMeasuredHeight();
                kw1 kw1Var = zc2Var.F;
                mr0 mr0Var = (mr0) view;
                float measuredHeight2 = ((((measuredHeight - kw1Var.R9) - kw1Var.ab) / 2.0f) - (mr0Var.getMeasuredHeight() / 2.0f)) + kw1Var.R9;
                mr0Var.setTranslationY(((((float) mr0Var.getTop()) > measuredHeight2 ? measuredHeight2 - mr0Var.getTop() : 0.0f) * floatValue) + ((1.0f - floatValue) * f));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight3 = zc2Var.G.getMeasuredHeight();
                kw1 kw1Var2 = zc2Var.F;
                wjc wjcVar = (wjc) view;
                float measuredHeight4 = ((((measuredHeight3 - kw1Var2.R9) - kw1Var2.ab) / 2.0f) - (wjcVar.getMeasuredHeight() / 2.0f)) + kw1Var2.R9;
                wjcVar.setTranslationY(((((float) wjcVar.getTop()) > measuredHeight4 ? measuredHeight4 - wjcVar.getTop() : 0.0f) * floatValue2) + ((1.0f - floatValue2) * f));
                break;
        }
    }
}
