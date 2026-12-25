// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class vz0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h01 b;

    public /* synthetic */ vz0(h01 h01Var, byte b) {
        this.a = b;
        this.b = h01Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h01 h01Var = this.b;
        switch (b) {
            case 0:
                h01Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yz0 yz0Var = h01Var.c;
                if (yz0Var != null) {
                    yz0Var.invalidate();
                    break;
                }
                break;
            case 1:
                h01Var.b0();
                break;
            case 2:
                h01Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yz0 yz0Var2 = h01Var.c;
                if (yz0Var2 != null) {
                    yz0Var2.invalidate();
                    break;
                }
                break;
            case 3:
                h01Var.b0();
                break;
            case 4:
                h01Var.b0();
                break;
            case 5:
                h01Var.b0();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                h01Var.s0(h01Var.a0.intValue(), intValue, intValue);
                break;
        }
    }
}
