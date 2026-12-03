// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class vm3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ pd9 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ViewPropertyAnimator d;
    public final /* synthetic */ rj3 e;

    public vm3(rj3 rj3Var, pd9 pd9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = rj3Var;
        this.b = pd9Var;
        this.d = viewPropertyAnimator;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                this.c.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pd9 pd9Var = this.b;
        rj3 rj3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                rj3Var.d(pd9Var);
                rj3Var.x.remove(pd9Var);
                rj3Var.A();
                break;
            default:
                viewPropertyAnimator.setListener(null);
                rj3Var.u(pd9Var);
                rj3Var.v.remove(pd9Var);
                rj3Var.A();
                View view = pd9Var.a;
                if (view instanceof nh3) {
                    ((nh3) view).setMoving(false);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                this.e.y();
                break;
        }
    }

    public vm3(rj3 rj3Var, pd9 pd9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = rj3Var;
        this.b = pd9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }
}
