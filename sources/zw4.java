// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zw4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ln0 b;

    public /* synthetic */ zw4(ln0 ln0Var, byte b) {
        this.a = b;
        this.b = ln0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ln0 ln0Var = this.b;
        switch (b) {
            case 0:
                ((kx4) ln0Var.c).invalidate();
                break;
            default:
                ((kx4) ln0Var.c).invalidate();
                break;
        }
    }
}
