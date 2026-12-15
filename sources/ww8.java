// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ww8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax8 b;

    public /* synthetic */ ww8(ax8 ax8Var, byte b) {
        this.a = b;
        this.b = ax8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ax8 ax8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (ax8Var.getParent() != null) {
                    ((ViewGroup) ax8Var.getParent()).removeView(ax8Var);
                    break;
                }
                break;
            case 1:
                if (ax8Var.getParent() != null) {
                    ((ViewGroup) ax8Var.getParent()).removeView(ax8Var);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                if (ax8Var.getParent() != null) {
                    ((ViewGroup) ax8Var.getParent()).removeView(ax8Var);
                    break;
                }
                break;
        }
    }
}
