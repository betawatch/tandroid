// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class wkb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ulb b;

    public /* synthetic */ wkb(ulb ulbVar, byte b) {
        this.a = b;
        this.b = ulbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ulb ulbVar = this.b;
        switch (b) {
            case 0:
                ulbVar.k2 = null;
                ulbVar.r.setTranslationY(0.0f);
                ulbVar.r.b(0.0f);
                break;
            case 1:
                ulbVar.n.removeView(ulbVar.N0);
                ulbVar.N0 = null;
                ulbVar.o2 = null;
                ulbVar.q2 = null;
                ulbVar.d1.M.b(ulbVar.g0 != 1);
                break;
            default:
                elb elbVar = ulbVar.E2;
                if (elbVar != null) {
                    if (elbVar.getParent() != null) {
                        ((ViewGroup) ulbVar.E2.getParent()).removeView(ulbVar.E2);
                    }
                    ulbVar.E2 = null;
                }
                ulbVar.G2 = null;
                super.onAnimationEnd(animator);
                break;
        }
    }
}
