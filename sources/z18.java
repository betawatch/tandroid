// default package

import android.animation.ValueAnimator;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z18 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k28 b;

    public /* synthetic */ z18(k28 k28Var, byte b) {
        this.a = b;
        this.b = k28Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k28 k28Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k28Var.b0 = floatValue;
                k28Var.h(floatValue);
                k28Var.setAlpha(k28Var.b0);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = k28Var.e;
                b6Var.setScaleX(hl.S1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(hl.S1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(hl.S1(0.0f, 1.0f, floatValue2));
                TextView textView = k28Var.x;
                textView.setScaleX(hl.S1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(hl.S1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(hl.S1(1.0f, 0.0f, floatValue2));
                k28Var.s.setAlpha(hl.S1(0.0f, 1.0f, floatValue2));
                break;
        }
    }
}
