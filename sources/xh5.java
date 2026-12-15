// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xh5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg5 b;
    public final /* synthetic */ zh5 c;

    public /* synthetic */ xh5(zh5 zh5Var, yg5 yg5Var, byte b) {
        this.a = b;
        this.c = zh5Var;
        this.b = yg5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zh5 zh5Var = this.c;
        yg5 yg5Var = this.b;
        switch (b) {
            case 0:
                zh5Var.O0 = null;
                yg5Var.F = false;
                yg5 yg5Var2 = zh5Var.F;
                if (yg5Var2 != null) {
                    if (yg5Var2.getParent() != null) {
                        zh5Var.removeView(zh5Var.F);
                        zh5Var.F.e();
                    }
                    zh5Var.F = null;
                    break;
                }
                break;
            case 1:
                zh5Var.y.e();
                zh5Var.r = null;
                yg5Var.r = false;
                if (!zh5Var.b) {
                    zh5Var.d();
                    zh5Var.E = null;
                    zh5Var.d = 0L;
                }
                zh5Var.c = zh5Var.b ? 1.0f : 0.0f;
                zh5Var.j();
                zh5Var.g(false);
                if (!zh5Var.b) {
                    zh5Var.l0.setVisibility(8);
                    zh5Var.m0.setVisibility(8);
                    zh5Var.f0.setVisibility(8);
                    zh5Var.g0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (yg5Var.getParent() != null) {
                    zh5Var.removeView(yg5Var);
                    yg5Var.e();
                    break;
                }
                break;
            default:
                if (yg5Var.getParent() != null) {
                    zh5Var.removeView(yg5Var);
                    yg5Var.e();
                    break;
                }
                break;
        }
    }
}
