// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wd0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ie0 b;

    public /* synthetic */ wd0(ie0 ie0Var, byte b) {
        this.a = b;
        this.b = ie0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ie0 ie0Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ie0Var.f = false;
                break;
            default:
                ie0Var.x0(false, ie0Var.J ? 1.0f : 0.0f);
                ie0Var.J = false;
                break;
        }
    }
}
