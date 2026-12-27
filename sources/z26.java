// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z26 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s b;

    public /* synthetic */ z26(s sVar, byte b) {
        this.a = b;
        this.b = sVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        s sVar = this.b;
        switch (b) {
            case 0:
                sVar.y.setArcReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sVar.I2 = floatValue;
                sVar.M.setAlpha(floatValue > 0.01f ? 0.0f : 1.0f);
                d36 d36Var = sVar.F2;
                if (d36Var != null) {
                    d36Var.invalidate();
                    break;
                }
                break;
            case 2:
                sVar.C2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = an.M(3.0f);
                GradientDrawable gradientDrawable = sVar.E2;
                dt4 dt4Var = sVar.M;
                gradientDrawable.setBounds(M, M, dt4Var.getWidth() - M, dt4Var.getHeight() - M);
                sVar.E2.setAlpha((int) (sVar.C2 * 255.0f));
                dt4Var.invalidate();
                break;
            case 3:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sVar.D0 = floatValue2;
                y5a y5aVar = sVar.V;
                if (y5aVar != null) {
                    y5aVar.G(floatValue2);
                    break;
                }
                break;
            case 4:
                sVar.y.setArcReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 5:
                sVar.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sVar.y2 = floatValue3;
                a5a a5aVar = sVar.y;
                a5aVar.setArcFade(floatValue3);
                a5aVar.setArcReveal((sVar.y2 * 0.3f) + 0.7f);
                break;
            default:
                sVar.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * sVar.getMeasuredHeight() * 0.5f;
                sVar.f0();
                break;
        }
    }
}
