// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zg5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dh5 b;

    public /* synthetic */ zg5(dh5 dh5Var, byte b) {
        this.a = b;
        this.b = dh5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dh5 dh5Var = this.b;
        switch (b) {
            case 0:
                dh5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dh5Var.i();
                bh5 bh5Var = dh5Var.a;
                if (bh5Var.getParent() != null) {
                    dh5Var.n.updateViewLayout(bh5Var, dh5Var.s);
                    break;
                }
                break;
            default:
                dh5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bh5 bh5Var2 = dh5Var.a;
                if (bh5Var2.getParent() != null) {
                    dh5Var.n.updateViewLayout(bh5Var2, dh5Var.s);
                    break;
                }
                break;
        }
    }
}
