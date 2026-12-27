// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class wk8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fm8 b;

    public /* synthetic */ wk8(fm8 fm8Var, byte b) {
        this.a = b;
        this.b = fm8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        bl8 bl8Var;
        Runnable runnable;
        byte b = this.a;
        fm8 fm8Var = this.b;
        switch (b) {
            case 0:
                fm8Var.X2 = 0.0f;
                fm8Var.V2.setAlpha(1.0f);
                fm8Var.V2.setVisibility(8);
                fm8Var.V2.k();
                break;
            default:
                super.onAnimationEnd(animator);
                fm8Var.r2.e();
                fm8Var.l2 = fm8Var.S1;
                yk8 yk8Var = fm8Var.F1;
                if (yk8Var != null && (runnable = yk8Var.x) != null) {
                    runnable.run();
                    yk8Var.x = null;
                }
                if (fm8Var.o1 && !fm8Var.Z1) {
                    gvb gvbVar = ((xub) fm8Var.u1).d;
                    if (gvbVar.y) {
                        gvbVar.y = false;
                        gvbVar.U();
                    }
                }
                if (!fm8Var.Z1 && (bl8Var = fm8Var.H2) != null) {
                    bl8Var.setVisibility(8);
                }
                fm8Var.z2 = true;
                fm8Var.invalidate();
                break;
        }
    }
}
