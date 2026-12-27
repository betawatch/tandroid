// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ys1 extends AnimatorListenerAdapter {
    public int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ qx1 d;

    public ys1(qx1 qx1Var, boolean z, Runnable runnable) {
        this.d = qx1Var;
        this.b = z;
        this.c = runnable;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        qx1 qx1Var = this.d;
        qx1Var.l6 = true;
        ((e) qx1Var).fragmentBeginToShow = true;
        qx1Var.Ea = null;
        if (this.b) {
            qx1Var.Ta = false;
        }
        aVar = ((e) qx1Var).actionBar;
        aVar.invalidate();
        qx1Var.q1.invalidate();
        an.i3(new sq1(this, (byte) 6), 32L);
        this.c.run();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i;
        super.onAnimationStart(animator);
        i = ((e) this.d).currentAccount;
        this.a = q28.f(i).p(null, this.a, true);
    }
}
