// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yne extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ooe b;

    public /* synthetic */ yne(ooe ooeVar, byte b) {
        this.a = b;
        this.b = ooeVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ooe ooeVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ooeVar.C0.invalidate();
                ooeVar.B0[1].setVisibility(8);
                ooeVar.h2 = null;
                break;
            case 1:
                ooeVar.O0[ooeVar.b1 == null ? (char) 2 : (char) 0].setVisibility(4);
                break;
            case 2:
                if (ooeVar.b1 == null) {
                    ooeVar.O0[0].setVisibility(4);
                    break;
                }
                break;
            case 3:
                ooeVar.G0 = null;
                break;
            case 4:
                if (ooeVar.I0.getTag() == null) {
                    ooeVar.I0.setVisibility(4);
                }
                ooeVar.M0 = null;
                break;
            case 5:
                if (ooeVar.J0.getTag() == null) {
                    ooeVar.J0.setVisibility(4);
                }
                ooeVar.N0 = null;
                break;
            case 6:
                ui1 ui1Var = ooeVar.m2;
                if (ui1Var != null) {
                    if (ui1Var.getParent() != null) {
                        ((ViewGroup) ooeVar.m2.getParent()).removeView(ooeVar.m2);
                    }
                    ooeVar.m2 = null;
                }
                ooeVar.o2 = null;
                super.onAnimationEnd(animator);
                break;
            default:
                if (!ooeVar.u1.a()) {
                    ooeVar.W1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
