// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class xc3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fd3 b;

    public /* synthetic */ xc3(fd3 fd3Var, zc9 zc9Var, byte b) {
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
