// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class wwc extends AnimatorListenerAdapter {
    public final /* synthetic */ j22 a;
    public final /* synthetic */ jxc b;
    public final /* synthetic */ xwc c;

    public wwc(xwc xwcVar, j22 j22Var, jxc jxcVar) {
        this.c = xwcVar;
        this.a = j22Var;
        this.b = jxcVar;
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
            gl.u1(this.b);
        }
    }
}
