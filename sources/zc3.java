// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class zc3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hd3 b;

    public /* synthetic */ zc3(hd3 hd3Var, xa9 xa9Var, byte b) {
        this.a = b;
        this.b = hd3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hd3 hd3Var = this.b;
        switch (b) {
            case 0:
                hd3Var.Q();
                break;
            default:
                hd3Var.M();
                break;
        }
    }
}
