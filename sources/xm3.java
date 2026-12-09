// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xm3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zm3 b;

    public /* synthetic */ xm3(zm3 zm3Var, byte b) {
        this.a = b;
        this.b = zm3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zm3 zm3Var = this.b;
        switch (b) {
            case 0:
                zm3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zm3Var.requestLayout();
                vv2 vv2Var = zm3Var.c;
                if (vv2Var != null) {
                    vv2Var.accept(Float.valueOf(zm3Var.a));
                    break;
                }
                break;
            default:
                zm3Var.getClass();
                zm3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zm3Var.requestLayout();
                vv2 vv2Var2 = zm3Var.c;
                if (vv2Var2 != null) {
                    vv2Var2.accept(Float.valueOf(zm3Var.a));
                    break;
                }
                break;
        }
    }
}
