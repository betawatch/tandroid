// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vl9 extends AnimatorListenerAdapter {
    public final /* synthetic */ ul9 a;
    public final /* synthetic */ wl9 b;

    public vl9(wl9 wl9Var, ul9 ul9Var) {
        this.b = wl9Var;
        this.a = ul9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ul9 ul9Var = this.a;
        ul9Var.setLayerType(0, null);
        this.b.d.removeView(ul9Var);
    }
}
