// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xz5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yz5 b;

    public /* synthetic */ xz5(yz5 yz5Var, byte b) {
        this.a = b;
        this.b = yz5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yz5 yz5Var = this.b;
        switch (b) {
            case 0:
                yz5Var.e.T1 = null;
                yz5Var.requestLayout();
                break;
            default:
                yz5Var.e.T1 = null;
                yz5Var.a = false;
                break;
        }
    }
}
