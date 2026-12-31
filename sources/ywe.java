// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ywe extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kxe b;

    public /* synthetic */ ywe(kxe kxeVar, byte b) {
        this.a = b;
        this.b = kxeVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kxe kxeVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                kxeVar.C0.invalidate();
                kxeVar.B0[1].setVisibility(8);
                kxeVar.h2 = null;
                break;
            case 1:
                kxeVar.O0[kxeVar.b1 == null ? (char) 2 : (char) 0].setVisibility(4);
                break;
            case 2:
                if (kxeVar.b1 == null) {
                    kxeVar.O0[0].setVisibility(4);
                    break;
                }
                break;
            case 3:
                kxeVar.G0 = null;
                break;
            case 4:
                if (kxeVar.I0.getTag() == null) {
                    kxeVar.I0.setVisibility(4);
                }
                kxeVar.M0 = null;
                break;
            case 5:
                if (kxeVar.J0.getTag() == null) {
                    kxeVar.J0.setVisibility(4);
                }
                kxeVar.N0 = null;
                break;
            case 6:
                ei1 ei1Var = kxeVar.m2;
                if (ei1Var != null) {
                    if (ei1Var.getParent() != null) {
                        ((ViewGroup) kxeVar.m2.getParent()).removeView(kxeVar.m2);
                    }
                    kxeVar.m2 = null;
                }
                kxeVar.o2 = null;
                super.onAnimationEnd(animator);
                break;
            default:
                if (!kxeVar.u1.a()) {
                    kxeVar.W1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
