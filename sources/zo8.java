// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zo8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp8 b;

    public /* synthetic */ zo8(bp8 bp8Var, byte b) {
        this.a = b;
        this.b = bp8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bp8 bp8Var = this.b;
        switch (b) {
            case 0:
                bp8Var.s = null;
                break;
            default:
                bp8Var.w = null;
                break;
        }
    }
}
