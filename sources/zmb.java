// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class zmb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xnb b;

    public /* synthetic */ zmb(xnb xnbVar, byte b) {
        this.a = b;
        this.b = xnbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xnb xnbVar = this.b;
        switch (b) {
            case 0:
                xnbVar.k2 = null;
                xnbVar.r.setTranslationY(0.0f);
                xnbVar.r.b(0.0f);
                break;
            case 1:
                xnbVar.n.removeView(xnbVar.N0);
                xnbVar.N0 = null;
                xnbVar.o2 = null;
                xnbVar.q2 = null;
                xnbVar.d1.M.b(xnbVar.g0 != 1);
                break;
            default:
                hnb hnbVar = xnbVar.E2;
                if (hnbVar != null) {
                    if (hnbVar.getParent() != null) {
                        ((ViewGroup) xnbVar.E2.getParent()).removeView(xnbVar.E2);
                    }
                    xnbVar.E2 = null;
                }
                xnbVar.G2 = null;
                super.onAnimationEnd(animator);
                break;
        }
    }
}
