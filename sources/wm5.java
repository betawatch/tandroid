// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wm5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bn5 b;

    public /* synthetic */ wm5(bn5 bn5Var, byte b) {
        this.a = b;
        this.b = bn5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bn5 bn5Var = this.b;
        switch (b) {
            case 0:
                bn5Var.b.setVisibility(8);
                bn5Var.I = false;
                bn5Var.J = 0.0f;
                break;
            default:
                bn5Var.e.setVisibility(8);
                break;
        }
    }
}
