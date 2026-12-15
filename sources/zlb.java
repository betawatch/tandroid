// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class zlb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ plb b;

    public /* synthetic */ zlb(plb plbVar, byte b) {
        this.a = b;
        this.b = plbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        plb plbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                gmb gmbVar = plbVar.b;
                jn9 jn9Var = gmbVar.u1;
                if (jn9Var != null) {
                    jn9Var.b();
                    gmbVar.w.removeView(gmbVar.u1);
                }
                gmbVar.u1 = null;
                gmbVar.U();
                break;
            default:
                super.onAnimationEnd(animator);
                jn9 jn9Var2 = plbVar.b.u1;
                if (jn9Var2 != null) {
                    jn9Var2.a(true);
                    break;
                }
                break;
        }
    }
}
