// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class vof extends AnimatorListenerAdapter {
    public final /* synthetic */ v22 a;
    public final /* synthetic */ hpf b;
    public final /* synthetic */ wof c;

    public vof(wof wofVar, v22 v22Var, hpf hpfVar) {
        this.c = wofVar;
        this.a = v22Var;
        this.b = hpfVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.c.a(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.c.a(true);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        if (this.a != null) {
            nm.x1(this.b);
        }
    }
}
