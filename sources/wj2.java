// default package

import android.animation.Animator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class wj2 implements Animator.AnimatorListener {
    public final /* synthetic */ xj2 a;
    public final /* synthetic */ zj2 b;

    public wj2(zj2 zj2Var, xj2 xj2Var) {
        this.b = zj2Var;
        this.a = xj2Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        zj2 zj2Var = this.b;
        xj2 xj2Var = this.a;
        zj2Var.a(1.0f, xj2Var, true);
        xj2Var.k = xj2Var.e;
        xj2Var.l = xj2Var.f;
        xj2Var.m = xj2Var.g;
        xj2Var.a((xj2Var.j + 1) % xj2Var.i.length);
        if (!zj2Var.f) {
            zj2Var.e += 1.0f;
            return;
        }
        zj2Var.f = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (xj2Var.n) {
            xj2Var.n = false;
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
