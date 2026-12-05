// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yb9 extends AnimatorListenerAdapter {
    public final /* synthetic */ xb9 a;
    public final /* synthetic */ zb9 b;

    public yb9(zb9 zb9Var, xb9 xb9Var) {
        this.b = zb9Var;
        this.a = xb9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        xb9 xb9Var = this.a;
        xb9Var.setLayerType(0, null);
        this.b.d.removeView(xb9Var);
    }
}
