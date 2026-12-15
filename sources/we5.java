// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class we5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf5 b;

    public /* synthetic */ we5(xf5 xf5Var, byte b) {
        this.a = b;
        this.b = xf5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xf5 xf5Var = this.b;
        switch (b) {
            case 0:
                xf5Var.K1.setVisibility(4);
                xf5Var.L1.setVisibility(4);
                xf5Var.J1.setVisibility(4);
                break;
            default:
                xf5Var.W1 = null;
                break;
        }
    }
}
