// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yn5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zn5 b;

    public /* synthetic */ yn5(zn5 zn5Var, byte b) {
        this.a = b;
        this.b = zn5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zn5 zn5Var = this.b;
        switch (b) {
            case 0:
                zn5Var.R0 = null;
                zn5Var.H.I = false;
                ym5 ym5Var = zn5Var.I;
                if (ym5Var != null) {
                    if (ym5Var.getParent() != null) {
                        zn5Var.removeView(zn5Var.I);
                        zn5Var.I.e();
                    }
                    zn5Var.I = null;
                    break;
                }
                break;
            case 1:
                super.onAnimationEnd(animator);
                zn5Var.N0 = null;
                zn5Var.M0 = 0.0f;
                zn5Var.invalidate();
                break;
            default:
                zn5Var.F0 = null;
                zn5Var.C0 = 1.0f;
                zn5Var.v0 = 0.0f;
                zn5Var.w0 = 0.0f;
                zn5Var.invalidate();
                break;
        }
    }
}
