// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wn3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn3 b;

    public /* synthetic */ wn3(yn3 yn3Var, byte b) {
        this.a = b;
        this.b = yn3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yn3 yn3Var = this.b;
        switch (b) {
            case 0:
                yn3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yn3Var.requestLayout();
                pv2 pv2Var = yn3Var.c;
                if (pv2Var != null) {
                    pv2Var.accept(Float.valueOf(yn3Var.a));
                    break;
                }
                break;
            default:
                yn3Var.getClass();
                yn3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yn3Var.requestLayout();
                pv2 pv2Var2 = yn3Var.c;
                if (pv2Var2 != null) {
                    pv2Var2.accept(Float.valueOf(yn3Var.a));
                    break;
                }
                break;
        }
    }
}
