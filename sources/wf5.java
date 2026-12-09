// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wf5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yf5 b;

    public /* synthetic */ wf5(yf5 yf5Var, byte b) {
        this.a = b;
        this.b = yf5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yf5 yf5Var = this.b;
        switch (b) {
            case 0:
                yf5Var.F = false;
                yf5Var.invalidate();
                break;
            case 1:
                xf5 xf5Var = yf5Var.b0;
                float f = yf5Var.W ? 0.0f : 1.0f;
                yf5Var.a0 = f;
                xf5Var.setAlpha(f);
                xf5Var.setVisibility(yf5Var.W ? 8 : 0);
                yf5Var.a.invalidate();
                break;
            case 2:
                super.onAnimationEnd(animator);
                yf5Var.H0 = null;
                uf5 uf5Var = yf5Var.a;
                uf5Var.setRotationY(0.0f);
                if (!yf5Var.I0) {
                    uf5Var.d.a();
                    break;
                }
                break;
            case 3:
                yf5Var.F = false;
                break;
            default:
                yf5Var.F = false;
                break;
        }
    }
}
