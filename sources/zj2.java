// default package

import android.animation.Animator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class zj2 implements Animator.AnimatorListener {
    public final /* synthetic */ ak2 a;
    public final /* synthetic */ ck2 b;

    public zj2(ck2 ck2Var, ak2 ak2Var) {
        this.b = ck2Var;
        this.a = ak2Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        ck2 ck2Var = this.b;
        ak2 ak2Var = this.a;
        ck2Var.a(1.0f, ak2Var, true);
        ak2Var.k = ak2Var.e;
        ak2Var.l = ak2Var.f;
        ak2Var.m = ak2Var.g;
        ak2Var.a((ak2Var.j + 1) % ak2Var.i.length);
        if (!ck2Var.f) {
            ck2Var.e += 1.0f;
            return;
        }
        ck2Var.f = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (ak2Var.n) {
            ak2Var.n = false;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.b.e = 0.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }
}
