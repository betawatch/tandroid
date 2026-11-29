// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xsb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ stb b;

    public /* synthetic */ xsb(stb stbVar, byte b) {
        this.a = b;
        this.b = stbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        stb stbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                stbVar.z0.invalidate();
                stbVar.y0[1].setVisibility(8);
                stbVar.e2 = null;
                break;
            case 1:
                stbVar.D0 = null;
                break;
            case 2:
                if (stbVar.F0.getTag() == null) {
                    stbVar.F0.setVisibility(4);
                }
                stbVar.J0 = null;
                break;
            case 3:
                if (stbVar.G0.getTag() == null) {
                    stbVar.G0.setVisibility(4);
                }
                stbVar.K0 = null;
                break;
            case 4:
                gi1 gi1Var = stbVar.j2;
                if (gi1Var != null) {
                    if (gi1Var.getParent() != null) {
                        ((ViewGroup) stbVar.j2.getParent()).removeView(stbVar.j2);
                    }
                    stbVar.j2 = null;
                }
                stbVar.l2 = null;
                super.onAnimationEnd(animator);
                break;
            default:
                if (!stbVar.r1.a()) {
                    stbVar.T1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
