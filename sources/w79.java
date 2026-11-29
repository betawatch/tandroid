// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class w79 extends AnimatorListenerAdapter {
    public final /* synthetic */ v79 a;
    public final /* synthetic */ x79 b;

    public w79(x79 x79Var, v79 v79Var) {
        this.b = x79Var;
        this.a = v79Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        v79 v79Var = this.a;
        v79Var.setLayerType(0, null);
        this.b.d.removeView(v79Var);
    }
}
