// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wc0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ id0 b;

    public /* synthetic */ wc0(id0 id0Var, byte b) {
        this.a = b;
        this.b = id0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        id0 id0Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                id0Var.f = false;
                break;
            default:
                id0Var.w0(false, id0Var.J ? 1.0f : 0.0f);
                id0Var.J = false;
                break;
        }
    }
}
