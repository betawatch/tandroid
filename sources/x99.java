// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class x99 extends AnimatorListenerAdapter {
    public final /* synthetic */ w99 a;
    public final /* synthetic */ y99 b;

    public x99(y99 y99Var, w99 w99Var) {
        this.b = y99Var;
        this.a = w99Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        w99 w99Var = this.a;
        w99Var.setLayerType(0, null);
        this.b.d.removeView(w99Var);
    }
}
