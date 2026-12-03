// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wv4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv4 b;

    public /* synthetic */ wv4(zv4 zv4Var, byte b) {
        this.a = b;
        this.b = zv4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zv4 zv4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                zv4Var.b.d = 0.0f;
                zv4Var.e0 = null;
                zv4Var.j(zv4Var.M);
                break;
            case 1:
                super.onAnimationEnd(animator);
                zv4Var.b.d = 0.0f;
                zv4Var.e0 = null;
                zv4Var.j(zv4Var.M);
                break;
            case 2:
                super.onAnimationEnd(animator);
                zv4Var.b.d = 0.0f;
                zv4Var.e0 = null;
                zv4Var.j(zv4Var.M);
                break;
            default:
                super.onAnimationEnd(animator);
                zv4Var.b.d = 0.0f;
                zv4Var.e0 = null;
                zv4Var.j(zv4Var.M);
                break;
        }
    }
}
