// default package

import android.animation.ValueAnimator;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class v48 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g58 b;

    public /* synthetic */ v48(g58 g58Var, byte b) {
        this.a = b;
        this.b = g58Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        g58 g58Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g58Var.e0 = floatValue;
                g58Var.h(floatValue);
                g58Var.setAlpha(g58Var.e0);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c6 c6Var = g58Var.e;
                c6Var.setScaleX(pm.V1(0.8f, 1.0f, floatValue2));
                c6Var.setScaleY(pm.V1(0.8f, 1.0f, floatValue2));
                c6Var.setAlpha(pm.V1(0.0f, 1.0f, floatValue2));
                TextView textView = g58Var.x;
                textView.setScaleX(pm.V1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(pm.V1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(pm.V1(1.0f, 0.0f, floatValue2));
                g58Var.s.setAlpha(pm.V1(0.0f, 1.0f, floatValue2));
                break;
        }
    }
}
