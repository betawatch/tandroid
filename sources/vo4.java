// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vo4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp4 b;

    public /* synthetic */ vo4(bp4 bp4Var, byte b) {
        this.a = b;
        this.b = bp4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bp4 bp4Var = this.b;
        switch (b) {
            case 0:
                if (bp4Var.G0 == animator) {
                    bp4Var.G0 = null;
                    break;
                }
                break;
            default:
                bp4Var.c0 = bp4Var.h0;
                bp4Var.g0 = bp4Var.k0;
                bp4Var.d0 = bp4Var.i0;
                bp4Var.e0 = bp4Var.j0;
                bp4Var.h0 = -1;
                bp4Var.i0 = -1;
                bp4Var.j0 = -1;
                bp4Var.k0 = -1;
                break;
        }
    }
}
