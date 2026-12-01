// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class zub extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uvb b;

    public /* synthetic */ zub(uvb uvbVar, byte b) {
        this.a = b;
        this.b = uvbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uvb uvbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                uvbVar.z0.invalidate();
                uvbVar.y0[1].setVisibility(8);
                uvbVar.e2 = null;
                break;
            case 1:
                uvbVar.D0 = null;
                break;
            case 2:
                if (uvbVar.F0.getTag() == null) {
                    uvbVar.F0.setVisibility(4);
                }
                uvbVar.J0 = null;
                break;
            case 3:
                if (uvbVar.G0.getTag() == null) {
                    uvbVar.G0.setVisibility(4);
                }
                uvbVar.K0 = null;
                break;
            case 4:
                uh1 uh1Var = uvbVar.j2;
                if (uh1Var != null) {
                    if (uh1Var.getParent() != null) {
                        ((ViewGroup) uvbVar.j2.getParent()).removeView(uvbVar.j2);
                    }
                    uvbVar.j2 = null;
                }
                uvbVar.l2 = null;
                super.onAnimationEnd(animator);
                break;
            default:
                if (!uvbVar.r1.b()) {
                    uvbVar.T1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
