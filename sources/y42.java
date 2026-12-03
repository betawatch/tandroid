// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class y42 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ z42 b;

    public y42(z42 z42Var) {
        this.b = z42Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z42 z42Var = this.b;
        switch (b) {
            case 0:
                ((b52) z42Var.d).V.e();
                break;
            default:
                kn4 kn4Var = z42Var.b;
                kn4Var.setAlpha(1.0f);
                zc9.w0(kn4Var);
                ((b52) z42Var.d).Y.K.removeView(kn4Var);
                break;
        }
    }

    public y42(z42 z42Var, zc9 zc9Var) {
        this.b = z42Var;
    }
}
