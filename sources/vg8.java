// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vg8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg8 b;

    public /* synthetic */ vg8(xg8 xg8Var, byte b) {
        this.a = b;
        this.b = xg8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xg8 xg8Var = this.b;
        switch (b) {
            case 0:
                xg8Var.s = null;
                break;
            default:
                xg8Var.w = null;
                break;
        }
    }
}
