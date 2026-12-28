// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class zib extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xjb b;

    public /* synthetic */ zib(xjb xjbVar, byte b) {
        this.a = b;
        this.b = xjbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xjb xjbVar = this.b;
        switch (b) {
            case 0:
                xjbVar.n2 = null;
                xjbVar.r.setTranslationY(0.0f);
                xjbVar.r.b(0.0f);
                break;
            case 1:
                xjbVar.n.removeView(xjbVar.Q0);
                xjbVar.Q0 = null;
                xjbVar.r2 = null;
                xjbVar.t2 = null;
                xjbVar.g1.P.b(xjbVar.j0 != 1);
                break;
            default:
                hjb hjbVar = xjbVar.H2;
                if (hjbVar != null) {
                    if (hjbVar.getParent() != null) {
                        ((ViewGroup) xjbVar.H2.getParent()).removeView(xjbVar.H2);
                    }
                    xjbVar.H2 = null;
                }
                xjbVar.J2 = null;
                super.onAnimationEnd(animator);
                break;
        }
    }
}
