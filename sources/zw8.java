// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zw8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dx8 b;

    public /* synthetic */ zw8(dx8 dx8Var, byte b) {
        this.a = b;
        this.b = dx8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dx8 dx8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (dx8Var.getParent() != null) {
                    ((ViewGroup) dx8Var.getParent()).removeView(dx8Var);
                    break;
                }
                break;
            case 1:
                if (dx8Var.getParent() != null) {
                    ((ViewGroup) dx8Var.getParent()).removeView(dx8Var);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                if (dx8Var.getParent() != null) {
                    ((ViewGroup) dx8Var.getParent()).removeView(dx8Var);
                    break;
                }
                break;
        }
    }
}
