// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class yb0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lc0 b;

    public /* synthetic */ yb0(lc0 lc0Var, byte b) {
        this.a = b;
        this.b = lc0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lc0 lc0Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                lc0Var.f = false;
                break;
            default:
                lc0Var.n0(false, lc0Var.G ? 1.0f : 0.0f);
                lc0Var.G = false;
                break;
        }
    }
}
