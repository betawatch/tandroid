// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
