// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zs8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ at8 b;

    public /* synthetic */ zs8(at8 at8Var, byte b) {
        this.a = b;
        this.b = at8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        at8 at8Var = this.b;
        switch (b) {
            case 0:
                at8Var.a.n.setVisibility(8);
                break;
            default:
                at8Var.a.h.setVisibility(8);
                break;
        }
    }
}
