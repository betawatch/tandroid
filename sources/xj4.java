// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class xj4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk4 b;

    public /* synthetic */ xj4(dk4 dk4Var, byte b) {
        this.a = b;
        this.b = dk4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dk4 dk4Var = this.b;
        switch (b) {
            case 0:
                if (dk4Var.D0 == animator) {
                    dk4Var.D0 = null;
                    break;
                }
                break;
            default:
                dk4Var.W = dk4Var.e0;
                dk4Var.d0 = dk4Var.h0;
                dk4Var.a0 = dk4Var.f0;
                dk4Var.b0 = dk4Var.g0;
                dk4Var.e0 = -1;
                dk4Var.f0 = -1;
                dk4Var.g0 = -1;
                dk4Var.h0 = -1;
                break;
        }
    }
}
