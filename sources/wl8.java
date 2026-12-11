// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wl8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yl8 b;

    public /* synthetic */ wl8(yl8 yl8Var, byte b) {
        this.a = b;
        this.b = yl8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yl8 yl8Var = this.b;
        switch (b) {
            case 0:
                yl8Var.getClass();
                yl8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yl8Var.invalidate();
                break;
            default:
                yl8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yl8Var.invalidate();
                break;
        }
    }
}
