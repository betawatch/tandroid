// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                qlc qlcVar = (qlc) view;
                float measuredHeight4 = ((((measuredHeight3 - gw1Var2.R9) - gw1Var2.db) / 2.0f) - (qlcVar.getMeasuredHeight() / 2.0f)) + gw1Var2.R9;
                qlcVar.setTranslationY(((((float) qlcVar.getTop()) > measuredHeight4 ? measuredHeight4 - qlcVar.getTop() : 0.0f) * floatValue2) + ((1.0f - floatValue2) * f));
                break;
        }
    }
}
