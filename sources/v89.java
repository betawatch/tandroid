// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v89 extends AnimatorListenerAdapter {
    public final /* synthetic */ u89 a;
    public final /* synthetic */ w89 b;

    public v89(w89 w89Var, u89 u89Var) {
        this.b = w89Var;
        this.a = u89Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        u89 u89Var = this.a;
        u89Var.setLayerType(0, null);
        this.b.d.removeView(u89Var);
    }
}
