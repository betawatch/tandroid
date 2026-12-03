// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class zhb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ phb b;

    public /* synthetic */ zhb(phb phbVar, byte b) {
        this.a = b;
        this.b = phbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        phb phbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                gib gibVar = phbVar.b;
                bk9 bk9Var = gibVar.u1;
                if (bk9Var != null) {
                    bk9Var.b();
                    gibVar.w.removeView(gibVar.u1);
                }
                gibVar.u1 = null;
                gibVar.U();
                break;
            default:
                super.onAnimationEnd(animator);
                bk9 bk9Var2 = phbVar.b.u1;
                if (bk9Var2 != null) {
                    bk9Var2.a(true);
                    break;
                }
                break;
        }
    }
}
