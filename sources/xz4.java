// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xz4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a05 b;

    public /* synthetic */ xz4(a05 a05Var, byte b) {
        this.a = b;
        this.b = a05Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        a05 a05Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a05Var.R = floatValue;
                a05Var.d(gr2.f(floatValue, a05Var.P[2], a05Var.Q[2]));
                a05Var.n.setTextColor(gr2.f(a05Var.R, a05Var.P[3], a05Var.Q[3]));
                int[] iArr = a05Var.P;
                int f = gr2.f(0.25f, iArr[1], iArr[2]);
                int[] iArr2 = a05Var.Q;
                int f2 = gr2.f(a05Var.R, f, gr2.f(0.25f, iArr2[1], iArr2[2]));
                GradientDrawable gradientDrawable = a05Var.r;
                if (gradientDrawable != null) {
                    gradientDrawable.setColor(f2);
                }
                yf9[] yf9VarArr = a05Var.I;
                if (yf9VarArr != null) {
                    for (yf9 yf9Var : yf9VarArr) {
                        ord.G1(yf9Var.getBackground(), f2, false);
                    }
                }
                a05Var.invalidate();
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a05Var.y = floatValue2;
                a05Var.h.setTranslationY(a05Var.x + floatValue2);
                a05Var.n.setTranslationY(floatValue2);
                a05Var.invalidate();
                break;
            case 2:
                a05Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a05Var.invalidate();
                break;
            default:
                a05Var.c0 = w50.y((float) Math.pow((r6 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                a05Var.invalidate();
                break;
        }
    }
}
