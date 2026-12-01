// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class wfb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ugb b;

    public /* synthetic */ wfb(ugb ugbVar, byte b) {
        this.a = b;
        this.b = ugbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ugb ugbVar = this.b;
        switch (b) {
            case 0:
                ugbVar.k2 = null;
                ugbVar.r.setTranslationY(0.0f);
                ugbVar.r.b(0.0f);
                break;
            case 1:
                ugbVar.n.removeView(ugbVar.N0);
                ugbVar.N0 = null;
                ugbVar.o2 = null;
                ugbVar.q2 = null;
                ugbVar.d1.M.b(ugbVar.g0 != 1);
                break;
            default:
                egb egbVar = ugbVar.E2;
                if (egbVar != null) {
                    if (egbVar.getParent() != null) {
                        ((ViewGroup) ugbVar.E2.getParent()).removeView(ugbVar.E2);
                    }
                    ugbVar.E2 = null;
                }
                ugbVar.G2 = null;
                super.onAnimationEnd(animator);
                break;
        }
    }
}
