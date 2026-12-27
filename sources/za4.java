// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class za4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ db4 b;

    public /* synthetic */ za4(db4 db4Var, byte b) {
        this.a = b;
        this.b = db4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        db4 db4Var = this.b;
        switch (b) {
            case 0:
                db4Var.g(an.d2(db4Var.Q, db4Var.n0, db4Var.V.getAnimatedFraction()));
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                db4Var.s0 = floatValue;
                db4Var.setAlpha(floatValue);
                cb4 cb4Var = db4Var.M;
                if (cb4Var != null) {
                    cb4Var.setScaleX(Utilities.i(db4Var.s0 * 1.25f, 1.0f, 0.0f) * an.V1(0.9f, 1.0f, db4Var.o0));
                    db4Var.M.setScaleY(Utilities.i(db4Var.s0 * 1.25f, 1.0f, 0.0f) * an.V1(0.9f, 1.0f, db4Var.o0));
                    db4Var.M.setAlpha(Math.max(0.0f, db4Var.s0 - 0.8f) * db4Var.o0 * 5.0f);
                }
                db4Var.invalidate();
                break;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                db4Var.o0 = floatValue2;
                cb4 cb4Var2 = db4Var.M;
                if (cb4Var2 != null) {
                    cb4Var2.setScaleX(Utilities.i(db4Var.s0 * 1.25f, 1.0f, 0.0f) * an.V1(0.9f, 1.0f, floatValue2));
                    db4Var.M.setScaleY(Utilities.i(db4Var.s0 * 1.25f, 1.0f, 0.0f) * an.V1(0.9f, 1.0f, db4Var.o0));
                    db4Var.M.setAlpha(Math.max(0.0f, db4Var.s0 - 0.8f) * db4Var.o0 * 5.0f);
                    break;
                }
                break;
            case 3:
                db4Var.k();
                break;
            case 4:
                db4Var.k();
                break;
            default:
                float d2 = an.d2(db4Var.n0, db4Var.Q, valueAnimator.getAnimatedFraction());
                db4Var.T = d2;
                db4Var.g(d2);
                break;
        }
    }
}
