// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wm5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ym5 b;

    public /* synthetic */ wm5(ym5 ym5Var, byte b) {
        this.a = b;
        this.b = ym5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ym5 ym5Var = this.b;
        switch (b) {
            case 0:
                ym5Var.I = false;
                ym5Var.invalidate();
                break;
            case 1:
                xm5 xm5Var = ym5Var.e0;
                float f = ym5Var.c0 ? 0.0f : 1.0f;
                ym5Var.d0 = f;
                xm5Var.setAlpha(f);
                xm5Var.setVisibility(ym5Var.c0 ? 8 : 0);
                ym5Var.a.invalidate();
                break;
            case 2:
                super.onAnimationEnd(animator);
                ym5Var.K0 = null;
                um5 um5Var = ym5Var.a;
                um5Var.setRotationY(0.0f);
                if (!ym5Var.L0) {
                    um5Var.d.a();
                    break;
                }
                break;
            case 3:
                ym5Var.I = false;
                break;
            default:
                ym5Var.I = false;
                break;
        }
    }
}
