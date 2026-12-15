// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wg5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg5 b;

    public /* synthetic */ wg5(yg5 yg5Var, byte b) {
        this.a = b;
        this.b = yg5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yg5 yg5Var = this.b;
        switch (b) {
            case 0:
                yg5Var.F = false;
                yg5Var.invalidate();
                break;
            case 1:
                xg5 xg5Var = yg5Var.b0;
                float f = yg5Var.W ? 0.0f : 1.0f;
                yg5Var.a0 = f;
                xg5Var.setAlpha(f);
                xg5Var.setVisibility(yg5Var.W ? 8 : 0);
                yg5Var.a.invalidate();
                break;
            case 2:
                super.onAnimationEnd(animator);
                yg5Var.H0 = null;
                ug5 ug5Var = yg5Var.a;
                ug5Var.setRotationY(0.0f);
                if (!yg5Var.I0) {
                    ug5Var.d.a();
                    break;
                }
                break;
            case 3:
                yg5Var.F = false;
                break;
            default:
                yg5Var.F = false;
                break;
        }
    }
}
