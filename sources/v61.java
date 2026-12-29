// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class v61 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w61 b;

    public /* synthetic */ v61(w61 w61Var, byte b) {
        this.a = b;
        this.b = w61Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w61 w61Var = this.b;
        switch (b) {
            case 0:
                w61Var.Q = false;
                w61Var.e.t(null, false, true);
                break;
            default:
                w61Var.a0 = 1.0f;
                w61Var.invalidate();
                break;
        }
    }
}
