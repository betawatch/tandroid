// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vk4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cl4 b;

    public /* synthetic */ vk4(cl4 cl4Var, byte b) {
        this.a = b;
        this.b = cl4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cl4 cl4Var = this.b;
        switch (b) {
            case 0:
                if (cl4Var.G0 == animator) {
                    cl4Var.G0 = null;
                    break;
                }
                break;
            default:
                cl4Var.c0 = cl4Var.h0;
                cl4Var.g0 = cl4Var.k0;
                cl4Var.d0 = cl4Var.i0;
                cl4Var.e0 = cl4Var.j0;
                cl4Var.h0 = -1;
                cl4Var.i0 = -1;
                cl4Var.j0 = -1;
                cl4Var.k0 = -1;
                break;
        }
    }
}
