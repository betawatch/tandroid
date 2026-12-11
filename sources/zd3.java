// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class zd3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ he3 b;

    public /* synthetic */ zd3(he3 he3Var, zf9 zf9Var, byte b) {
        this.a = b;
        this.b = he3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        he3 he3Var = this.b;
        switch (b) {
            case 0:
                he3Var.Q();
                break;
            default:
                he3Var.M();
                break;
        }
    }
}
