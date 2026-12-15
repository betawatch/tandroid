// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class zkb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xlb b;

    public /* synthetic */ zkb(xlb xlbVar, byte b) {
        this.a = b;
        this.b = xlbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xlb xlbVar = this.b;
        switch (b) {
            case 0:
                xlbVar.k2 = null;
                xlbVar.r.setTranslationY(0.0f);
                xlbVar.r.b(0.0f);
                break;
            case 1:
                xlbVar.n.removeView(xlbVar.N0);
                xlbVar.N0 = null;
                xlbVar.o2 = null;
                xlbVar.q2 = null;
                xlbVar.d1.M.b(xlbVar.g0 != 1);
                break;
            default:
                hlb hlbVar = xlbVar.E2;
                if (hlbVar != null) {
                    if (hlbVar.getParent() != null) {
                        ((ViewGroup) xlbVar.E2.getParent()).removeView(xlbVar.E2);
                    }
                    xlbVar.E2 = null;
                }
                xlbVar.G2 = null;
                super.onAnimationEnd(animator);
                break;
        }
    }
}
