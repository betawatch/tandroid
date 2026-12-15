// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zj4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fk4 b;

    public /* synthetic */ zj4(fk4 fk4Var, byte b) {
        this.a = b;
        this.b = fk4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fk4 fk4Var = this.b;
        switch (b) {
            case 0:
                if (fk4Var.D0 == animator) {
                    fk4Var.D0 = null;
                    break;
                }
                break;
            default:
                fk4Var.W = fk4Var.e0;
                fk4Var.d0 = fk4Var.h0;
                fk4Var.a0 = fk4Var.f0;
                fk4Var.b0 = fk4Var.g0;
                fk4Var.e0 = -1;
                fk4Var.f0 = -1;
                fk4Var.g0 = -1;
                fk4Var.h0 = -1;
                break;
        }
    }
}
