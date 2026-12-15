// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class x58 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y58 b;

    public /* synthetic */ x58(y58 y58Var, byte b) {
        this.a = b;
        this.b = y58Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y58 y58Var = this.b;
        switch (b) {
            case 0:
                y58Var.K = null;
                y58Var.f.f(new e38(this, (byte) 1));
                break;
            default:
                y58Var.f.f(new e38(this, (byte) 2));
                break;
        }
    }
}
