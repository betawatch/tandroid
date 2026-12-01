// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
