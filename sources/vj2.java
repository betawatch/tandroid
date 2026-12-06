// default package

import android.animation.Animator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vj2 implements Animator.AnimatorListener {
    public final /* synthetic */ wj2 a;
    public final /* synthetic */ yj2 b;

    public vj2(yj2 yj2Var, wj2 wj2Var) {
        this.b = yj2Var;
        this.a = wj2Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        yj2 yj2Var = this.b;
        wj2 wj2Var = this.a;
        yj2Var.a(1.0f, wj2Var, true);
        wj2Var.k = wj2Var.e;
        wj2Var.l = wj2Var.f;
        wj2Var.m = wj2Var.g;
        wj2Var.a((wj2Var.j + 1) % wj2Var.i.length);
        if (!yj2Var.f) {
            yj2Var.e += 1.0f;
            return;
        }
        yj2Var.f = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (wj2Var.n) {
            wj2Var.n = false;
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
