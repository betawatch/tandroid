// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xn5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ym5 b;
    public final /* synthetic */ zn5 c;

    public /* synthetic */ xn5(zn5 zn5Var, ym5 ym5Var, byte b) {
        this.a = b;
        this.c = zn5Var;
        this.b = ym5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zn5 zn5Var = this.c;
        ym5 ym5Var = this.b;
        switch (b) {
            case 0:
                zn5Var.R0 = null;
                ym5Var.I = false;
                ym5 ym5Var2 = zn5Var.I;
                if (ym5Var2 != null) {
                    if (ym5Var2.getParent() != null) {
                        zn5Var.removeView(zn5Var.I);
                        zn5Var.I.e();
                    }
                    zn5Var.I = null;
                    break;
                }
                break;
            case 1:
                zn5Var.y.e();
                zn5Var.r = null;
                ym5Var.r = false;
                if (!zn5Var.b) {
                    zn5Var.d();
                    zn5Var.H = null;
                    zn5Var.d = 0L;
                }
                zn5Var.c = zn5Var.b ? 1.0f : 0.0f;
                zn5Var.j();
                zn5Var.g(false);
                if (!zn5Var.b) {
                    zn5Var.o0.setVisibility(8);
                    zn5Var.p0.setVisibility(8);
                    zn5Var.i0.setVisibility(8);
                    zn5Var.j0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (ym5Var.getParent() != null) {
                    zn5Var.removeView(ym5Var);
                    ym5Var.e();
                    break;
                }
                break;
            default:
                if (ym5Var.getParent() != null) {
                    zn5Var.removeView(ym5Var);
                    ym5Var.e();
                    break;
                }
                break;
        }
    }
}
