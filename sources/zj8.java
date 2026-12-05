// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zj8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ak8 b;

    public /* synthetic */ zj8(ak8 ak8Var, byte b) {
        this.a = b;
        this.b = ak8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ak8 ak8Var = this.b;
        switch (b) {
            case 0:
                ak8Var.a.n.setVisibility(8);
                break;
            default:
                ak8Var.a.h.setVisibility(8);
                break;
        }
    }
}
