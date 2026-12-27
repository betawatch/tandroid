// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wz4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zz4 b;

    public /* synthetic */ wz4(zz4 zz4Var, byte b) {
        this.a = b;
        this.b = zz4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zz4 zz4Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zz4Var.R = floatValue;
                zz4Var.d(fr2.f(floatValue, zz4Var.P[2], zz4Var.Q[2]));
                zz4Var.n.setTextColor(fr2.f(zz4Var.R, zz4Var.P[3], zz4Var.Q[3]));
                int[] iArr = zz4Var.P;
                int f = fr2.f(0.25f, iArr[1], iArr[2]);
                int[] iArr2 = zz4Var.Q;
                int f2 = fr2.f(zz4Var.R, f, fr2.f(0.25f, iArr2[1], iArr2[2]));
                GradientDrawable gradientDrawable = zz4Var.r;
                if (gradientDrawable != null) {
                    gradientDrawable.setColor(f2);
                }
                ye9[] ye9VarArr = zz4Var.I;
                if (ye9VarArr != null) {
                    for (ye9 ye9Var : ye9VarArr) {
                        fqd.G1(ye9Var.getBackground(), f2, false);
                    }
                }
                zz4Var.invalidate();
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zz4Var.y = floatValue2;
                zz4Var.h.setTranslationY(zz4Var.x + floatValue2);
                zz4Var.n.setTranslationY(floatValue2);
                zz4Var.invalidate();
                break;
            case 2:
                zz4Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zz4Var.invalidate();
                break;
            default:
                zz4Var.c0 = w50.y((float) Math.pow((r6 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                zz4Var.invalidate();
                break;
        }
    }
}
