// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w49 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z49 b;

    public /* synthetic */ w49(z49 z49Var, byte b) {
        this.a = b;
        this.b = z49Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z49 z49Var = this.b;
        switch (b) {
            case 0:
                z49Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3 mh3Var = z49Var.H;
                if (mh3Var != null) {
                    mh3Var.invalidate();
                    break;
                }
                break;
            case 1:
                z49Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3 mh3Var2 = z49Var.H;
                if (mh3Var2 != null) {
                    mh3Var2.invalidate();
                    break;
                }
                break;
            case 2:
                z49Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3 mh3Var3 = z49Var.H;
                if (mh3Var3 != null) {
                    mh3Var3.invalidate();
                    break;
                }
                break;
            case 3:
                z49Var.getClass();
                z49Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                mh3 mh3Var4 = z49Var.H;
                if (mh3Var4 != null) {
                    mh3Var4.invalidate();
                    break;
                }
                break;
            case 4:
                z49Var.getClass();
                z49Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z49Var.F = true;
                mh3 mh3Var5 = z49Var.H;
                if (mh3Var5 != null) {
                    mh3Var5.invalidate();
                    break;
                }
                break;
            case 5:
                z49Var.getClass();
                z49Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z49Var.F = false;
                mh3 mh3Var6 = z49Var.H;
                if (mh3Var6 != null) {
                    mh3Var6.invalidate();
                    break;
                }
                break;
            case 6:
                z49Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3 mh3Var7 = z49Var.H;
                if (mh3Var7 != null) {
                    mh3Var7.invalidate();
                }
                qm0 qm0Var = z49Var.I;
                if (qm0Var != null) {
                    qm0Var.invalidate();
                    break;
                }
                break;
            default:
                z49Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3 mh3Var8 = z49Var.H;
                if (mh3Var8 != null) {
                    mh3Var8.invalidate();
                }
                qm0 qm0Var2 = z49Var.I;
                if (qm0Var2 != null) {
                    qm0Var2.invalidate();
                    break;
                }
                break;
        }
    }
}
