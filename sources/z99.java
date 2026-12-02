// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class z99 extends AnimatorListenerAdapter {
    public final /* synthetic */ y99 a;
    public final /* synthetic */ aa9 b;

    public z99(aa9 aa9Var, y99 y99Var) {
        this.b = aa9Var;
        this.a = y99Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        y99 y99Var = this.a;
        y99Var.setLayerType(0, null);
        this.b.d.removeView(y99Var);
    }
}
