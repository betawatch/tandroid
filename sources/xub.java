// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xub extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ svb b;

    public /* synthetic */ xub(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                svbVar.z0.invalidate();
                svbVar.y0[1].setVisibility(8);
                svbVar.e2 = null;
                break;
            case 1:
                svbVar.D0 = null;
                break;
            case 2:
                if (svbVar.F0.getTag() == null) {
                    svbVar.F0.setVisibility(4);
                }
                svbVar.J0 = null;
                break;
            case 3:
                if (svbVar.G0.getTag() == null) {
                    svbVar.G0.setVisibility(4);
                }
                svbVar.K0 = null;
                break;
            case 4:
                uh1 uh1Var = svbVar.j2;
                if (uh1Var != null) {
                    if (uh1Var.getParent() != null) {
                        ((ViewGroup) svbVar.j2.getParent()).removeView(svbVar.j2);
                    }
                    svbVar.j2 = null;
                }
                svbVar.l2 = null;
                super.onAnimationEnd(animator);
                break;
            default:
                if (!svbVar.r1.b()) {
                    svbVar.T1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
