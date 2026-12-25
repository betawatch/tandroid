// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class wtb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uub b;

    public /* synthetic */ wtb(uub uubVar, byte b) {
        this.a = b;
        this.b = uubVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uub uubVar = this.b;
        switch (b) {
            case 0:
                uubVar.n2 = null;
                uubVar.r.setTranslationY(0.0f);
                uubVar.r.b(0.0f);
                break;
            case 1:
                uubVar.n.removeView(uubVar.Q0);
                uubVar.Q0 = null;
                uubVar.r2 = null;
                uubVar.t2 = null;
                uubVar.g1.P.b(uubVar.j0 != 1);
                break;
            default:
                eub eubVar = uubVar.H2;
                if (eubVar != null) {
                    if (eubVar.getParent() != null) {
                        ((ViewGroup) uubVar.H2.getParent()).removeView(uubVar.H2);
                    }
                    uubVar.H2 = null;
                }
                uubVar.J2 = null;
                super.onAnimationEnd(animator);
                break;
        }
    }
}
