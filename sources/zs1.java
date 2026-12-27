// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zs1 extends AnimatorListenerAdapter {
    public int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ rx1 d;

    public zs1(rx1 rx1Var, boolean z, Runnable runnable) {
        this.d = rx1Var;
        this.b = z;
        this.c = runnable;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        rx1 rx1Var = this.d;
        rx1Var.l6 = true;
        ((e) rx1Var).fragmentBeginToShow = true;
        rx1Var.Ea = null;
        if (this.b) {
            rx1Var.Ta = false;
        }
        aVar = ((e) rx1Var).actionBar;
        aVar.invalidate();
        rx1Var.q1.invalidate();
        an.i3(new tq1(this, (byte) 6), 32L);
        this.c.run();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i;
        super.onAnimationStart(animator);
        i = ((e) this.d).currentAccount;
        this.a = e38.f(i).p(null, this.a, true);
    }
}
