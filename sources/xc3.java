// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class xc3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fd3 b;

    public /* synthetic */ xc3(fd3 fd3Var, yc9 yc9Var, byte b) {
        this.a = b;
        this.b = fd3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fd3 fd3Var = this.b;
        switch (b) {
            case 0:
                fd3Var.Q();
                break;
            default:
                fd3Var.M();
                break;
        }
    }
}
