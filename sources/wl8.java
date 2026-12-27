// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class wl8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fn8 b;

    public /* synthetic */ wl8(fn8 fn8Var, byte b) {
        this.a = b;
        this.b = fn8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        bm8 bm8Var;
        Runnable runnable;
        byte b = this.a;
        fn8 fn8Var = this.b;
        switch (b) {
            case 0:
                fn8Var.X2 = 0.0f;
                fn8Var.V2.setAlpha(1.0f);
                fn8Var.V2.setVisibility(8);
                fn8Var.V2.k();
                break;
            default:
                super.onAnimationEnd(animator);
                fn8Var.r2.e();
                fn8Var.l2 = fn8Var.S1;
                yl8 yl8Var = fn8Var.F1;
                if (yl8Var != null && (runnable = yl8Var.x) != null) {
                    runnable.run();
                    yl8Var.x = null;
                }
                if (fn8Var.o1 && !fn8Var.Z1) {
                    ewb ewbVar = ((vvb) fn8Var.u1).d;
                    if (ewbVar.y) {
                        ewbVar.y = false;
                        ewbVar.U();
                    }
                }
                if (!fn8Var.Z1 && (bm8Var = fn8Var.H2) != null) {
                    bm8Var.setVisibility(8);
                }
                fn8Var.z2 = true;
                fn8Var.invalidate();
                break;
        }
    }
}
