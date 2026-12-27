// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ya4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cb4 b;

    public /* synthetic */ ya4(cb4 cb4Var, byte b) {
        this.a = b;
        this.b = cb4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cb4 cb4Var = this.b;
        switch (b) {
            case 0:
                cb4Var.g(an.d2(cb4Var.Q, cb4Var.n0, cb4Var.V.getAnimatedFraction()));
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cb4Var.s0 = floatValue;
                cb4Var.setAlpha(floatValue);
                bb4 bb4Var = cb4Var.M;
                if (bb4Var != null) {
                    bb4Var.setScaleX(Utilities.i(cb4Var.s0 * 1.25f, 1.0f, 0.0f) * an.V1(0.9f, 1.0f, cb4Var.o0));
                    cb4Var.M.setScaleY(Utilities.i(cb4Var.s0 * 1.25f, 1.0f, 0.0f) * an.V1(0.9f, 1.0f, cb4Var.o0));
                    cb4Var.M.setAlpha(Math.max(0.0f, cb4Var.s0 - 0.8f) * cb4Var.o0 * 5.0f);
                }
                cb4Var.invalidate();
                break;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cb4Var.o0 = floatValue2;
                bb4 bb4Var2 = cb4Var.M;
                if (bb4Var2 != null) {
                    bb4Var2.setScaleX(Utilities.i(cb4Var.s0 * 1.25f, 1.0f, 0.0f) * an.V1(0.9f, 1.0f, floatValue2));
                    cb4Var.M.setScaleY(Utilities.i(cb4Var.s0 * 1.25f, 1.0f, 0.0f) * an.V1(0.9f, 1.0f, cb4Var.o0));
                    cb4Var.M.setAlpha(Math.max(0.0f, cb4Var.s0 - 0.8f) * cb4Var.o0 * 5.0f);
                    break;
                }
                break;
            case 3:
                cb4Var.k();
                break;
            case 4:
                cb4Var.k();
                break;
            default:
                float d2 = an.d2(cb4Var.n0, cb4Var.Q, valueAnimator.getAnimatedFraction());
                cb4Var.T = d2;
                cb4Var.g(d2);
                break;
        }
    }
}
