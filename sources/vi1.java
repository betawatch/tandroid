// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vi1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public final /* synthetic */ ax7 c;

    public /* synthetic */ vi1(ax7 ax7Var, byte b) {
        this.a = b;
        this.c = ax7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ax7 ax7Var = this.c;
        switch (b) {
            case 0:
                kj1 kj1Var = (kj1) ax7Var;
                kj1Var.r0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kj1Var.q0.invalidate();
                if (!this.b && kj1Var.r0 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            case 1:
                ne8 ne8Var = (ne8) ax7Var;
                ne8Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ne8Var.b0.invalidate();
                if (!this.b && ne8Var.c0 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            case 2:
                rlb rlbVar = (rlb) ax7Var;
                rlbVar.I2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                clb clbVar = rlbVar.H2;
                if (clbVar != null) {
                    clbVar.invalidate();
                }
                if (!this.b && rlbVar.I2 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            default:
                ooe ooeVar = (ooe) ax7Var;
                ooeVar.n2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ooeVar.m2.invalidate();
                if (!this.b && ooeVar.n2 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
        }
    }
}
