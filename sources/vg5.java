// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vg5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah5 b;

    public /* synthetic */ vg5(ah5 ah5Var, byte b) {
        this.a = b;
        this.b = ah5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ah5 ah5Var = this.b;
        switch (b) {
            case 0:
                ah5Var.b.setVisibility(8);
                ah5Var.F = false;
                ah5Var.G = 0.0f;
                break;
            default:
                ah5Var.e.setVisibility(8);
                break;
        }
    }
}
