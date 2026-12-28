// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vs7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ st7 b;

    public /* synthetic */ vs7(st7 st7Var, byte b) {
        this.a = b;
        this.b = st7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        st7 st7Var = this.b;
        switch (b) {
            case 0:
                st7Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                st7Var.m2();
                break;
            default:
                st7Var.v1();
                break;
        }
    }
}
