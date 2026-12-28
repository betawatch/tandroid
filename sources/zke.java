// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zke extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ple b;

    public /* synthetic */ zke(ple pleVar, byte b) {
        this.a = b;
        this.b = pleVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ple pleVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                pleVar.C0.invalidate();
                pleVar.B0[1].setVisibility(8);
                pleVar.h2 = null;
                break;
            case 1:
                pleVar.O0[pleVar.b1 == null ? (char) 2 : (char) 0].setVisibility(4);
                break;
            case 2:
                if (pleVar.b1 == null) {
                    pleVar.O0[0].setVisibility(4);
                    break;
                }
                break;
            case 3:
                pleVar.G0 = null;
                break;
            case 4:
                if (pleVar.I0.getTag() == null) {
                    pleVar.I0.setVisibility(4);
                }
                pleVar.M0 = null;
                break;
            case 5:
                if (pleVar.J0.getTag() == null) {
                    pleVar.J0.setVisibility(4);
                }
                pleVar.N0 = null;
                break;
            case 6:
                ti1 ti1Var = pleVar.m2;
                if (ti1Var != null) {
                    if (ti1Var.getParent() != null) {
                        ((ViewGroup) pleVar.m2.getParent()).removeView(pleVar.m2);
                    }
                    pleVar.m2 = null;
                }
                pleVar.o2 = null;
                super.onAnimationEnd(animator);
                break;
            default:
                if (!pleVar.u1.a()) {
                    pleVar.W1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
