// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xw8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bx8 b;

    public /* synthetic */ xw8(bx8 bx8Var, byte b) {
        this.a = b;
        this.b = bx8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bx8 bx8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (bx8Var.getParent() != null) {
                    ((ViewGroup) bx8Var.getParent()).removeView(bx8Var);
                    break;
                }
                break;
            case 1:
                if (bx8Var.getParent() != null) {
                    ((ViewGroup) bx8Var.getParent()).removeView(bx8Var);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                if (bx8Var.getParent() != null) {
                    ((ViewGroup) bx8Var.getParent()).removeView(bx8Var);
                    break;
                }
                break;
        }
    }
}
