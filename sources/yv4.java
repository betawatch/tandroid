// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class yv4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw4 b;

    public /* synthetic */ yv4(bw4 bw4Var, byte b) {
        this.a = b;
        this.b = bw4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bw4 bw4Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw4Var.R = floatValue;
                bw4Var.d(so2.f(floatValue, bw4Var.P[2], bw4Var.Q[2]));
                bw4Var.n.setTextColor(so2.f(bw4Var.R, bw4Var.P[3], bw4Var.Q[3]));
                int[] iArr = bw4Var.P;
                int f = so2.f(0.25f, iArr[1], iArr[2]);
                int[] iArr2 = bw4Var.Q;
                int f2 = so2.f(bw4Var.R, f, so2.f(0.25f, iArr2[1], iArr2[2]));
                GradientDrawable gradientDrawable = bw4Var.r;
                if (gradientDrawable != null) {
                    gradientDrawable.setColor(f2);
                }
                r89[] r89VarArr = bw4Var.I;
                if (r89VarArr != null) {
                    for (r89 r89Var : r89VarArr) {
                        yle.G1(r89Var.getBackground(), f2, false);
                    }
                }
                bw4Var.invalidate();
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw4Var.y = floatValue2;
                bw4Var.h.setTranslationY(bw4Var.x + floatValue2);
                bw4Var.n.setTranslationY(floatValue2);
                bw4Var.invalidate();
                break;
            case 2:
                bw4Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw4Var.invalidate();
                break;
            default:
                bw4Var.c0 = h50.y((float) Math.pow((r6 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                bw4Var.invalidate();
                break;
        }
    }
}
