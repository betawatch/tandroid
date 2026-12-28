// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class xl8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yl8 b;

    public /* synthetic */ xl8(yl8 yl8Var, byte b) {
        this.a = b;
        this.b = yl8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yl8 yl8Var = this.b;
        switch (b) {
            case 0:
                yl8Var.a.n.setVisibility(8);
                break;
            default:
                yl8Var.a.h.setVisibility(8);
                break;
        }
    }
}
