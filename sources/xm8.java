// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class xm8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ym8 b;

    public /* synthetic */ xm8(ym8 ym8Var, byte b) {
        this.a = b;
        this.b = ym8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ym8 ym8Var = this.b;
        switch (b) {
            case 0:
                ym8Var.h = false;
                ym8Var.a = ym8Var.c;
                ym8Var.invalidate();
                int i = ym8Var.K;
                if (i >= 0) {
                    ym8Var.b(i);
                    ym8Var.K = -1;
                    break;
                }
                break;
            default:
                ym8Var.n = false;
                ym8Var.h = false;
                ym8Var.invalidate();
                int i2 = ym8Var.K;
                if (i2 >= 0) {
                    ym8Var.b(i2);
                    ym8Var.K = -1;
                }
                ym8Var.a();
                break;
        }
    }
}
