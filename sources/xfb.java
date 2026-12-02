// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class xfb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vgb b;

    public /* synthetic */ xfb(vgb vgbVar, byte b) {
        this.a = b;
        this.b = vgbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vgb vgbVar = this.b;
        switch (b) {
            case 0:
                vgbVar.k2 = null;
                vgbVar.r.setTranslationY(0.0f);
                vgbVar.r.b(0.0f);
                break;
            case 1:
                vgbVar.n.removeView(vgbVar.N0);
                vgbVar.N0 = null;
                vgbVar.o2 = null;
                vgbVar.q2 = null;
                vgbVar.d1.M.b(vgbVar.g0 != 1);
                break;
            default:
                fgb fgbVar = vgbVar.E2;
                if (fgbVar != null) {
                    if (fgbVar.getParent() != null) {
                        ((ViewGroup) vgbVar.E2.getParent()).removeView(vgbVar.E2);
                    }
                    vgbVar.E2 = null;
                }
                vgbVar.G2 = null;
                super.onAnimationEnd(animator);
                break;
        }
    }
}
