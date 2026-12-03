// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class zb0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mc0 b;

    public /* synthetic */ zb0(mc0 mc0Var, byte b) {
        this.a = b;
        this.b = mc0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mc0 mc0Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                mc0Var.f = false;
                break;
            default:
                mc0Var.n0(false, mc0Var.G ? 1.0f : 0.0f);
                mc0Var.G = false;
                break;
        }
    }
}
