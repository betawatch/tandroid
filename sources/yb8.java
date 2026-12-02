// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class yb8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bc8 b;

    public /* synthetic */ yb8(bc8 bc8Var, byte b) {
        this.a = b;
        this.b = bc8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bc8 bc8Var = this.b;
        switch (b) {
            case 0:
                bc8Var.s1 = null;
                break;
            default:
                bc8Var.t1 = null;
                break;
        }
    }
}
