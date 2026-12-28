// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class w72 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o82 b;

    public /* synthetic */ w72(o82 o82Var, byte b) {
        this.a = b;
        this.b = o82Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o82 o82Var = this.b;
        switch (b) {
            case 0:
                o82Var.T.setTranslationY(0.0f);
                break;
            case 1:
                o82Var.T.setTranslationY(0.0f);
                break;
            default:
                o82Var.u1 = false;
                o82Var.T.setTranslationY(0.0f);
                o82Var.p0();
                break;
        }
    }
}
