// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vv1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wn7 b;

    public /* synthetic */ vv1(wn7 wn7Var, byte b) {
        this.a = b;
        this.b = wn7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wn7 wn7Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                wn7Var.u(1.0f);
                break;
            default:
                super.onAnimationEnd(animator);
                wn7Var.u(1.0f);
                break;
        }
    }
}
