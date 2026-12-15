// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yc2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ cd2 c;
    public final /* synthetic */ View d;

    public /* synthetic */ yc2(cd2 cd2Var, View view, float f, byte b) {
        this.a = b;
        this.c = cd2Var;
        this.d = view;
        this.b = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        View view = this.d;
        cd2 cd2Var = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight = cd2Var.G.getMeasuredHeight();
                gw1 gw1Var = cd2Var.F;
                nr0 nr0Var = (nr0) view;
                float measuredHeight2 = ((((measuredHeight - gw1Var.R9) - gw1Var.db) / 2.0f) - (nr0Var.getMeasuredHeight() / 2.0f)) + gw1Var.R9;
                nr0Var.setTranslationY(((((float) nr0Var.getTop()) > measuredHeight2 ? measuredHeight2 - nr0Var.getTop() : 0.0f) * floatValue) + ((1.0f - floatValue) * f));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float measuredHeight3 = cd2Var.G.getMeasuredHeight();
                gw1 gw1Var2 = cd2Var.F;
                mlc mlcVar = (mlc) view;
                float measuredHeight4 = ((((measuredHeight3 - gw1Var2.R9) - gw1Var2.db) / 2.0f) - (mlcVar.getMeasuredHeight() / 2.0f)) + gw1Var2.R9;
                mlcVar.setTranslationY(((((float) mlcVar.getTop()) > measuredHeight4 ? measuredHeight4 - mlcVar.getTop() : 0.0f) * floatValue2) + ((1.0f - floatValue2) * f));
                break;
        }
    }
}
