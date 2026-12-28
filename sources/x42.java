// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class x42 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ y42 b;

    public x42(y42 y42Var) {
        this.b = y42Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y42 y42Var = this.b;
        switch (b) {
            case 0:
                ((a52) y42Var.d).Y.e();
                break;
            default:
                kp4 kp4Var = y42Var.b;
                kp4Var.setAlpha(1.0f);
                vf9.w0(kp4Var);
                ((a52) y42Var.d).b0.N.removeView(kp4Var);
                break;
        }
    }

    public x42(y42 y42Var, vf9 vf9Var) {
        this.b = y42Var;
    }
}
