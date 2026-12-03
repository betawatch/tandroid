// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class yv4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw4 b;

    public /* synthetic */ yv4(bw4 bw4Var, byte b) {
        this.a = b;
        this.b = bw4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bw4 bw4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                bw4Var.b.d = 0.0f;
                bw4Var.e0 = null;
                bw4Var.j(bw4Var.M);
                break;
            case 1:
                super.onAnimationEnd(animator);
                bw4Var.b.d = 0.0f;
                bw4Var.e0 = null;
                bw4Var.j(bw4Var.M);
                break;
            case 2:
                super.onAnimationEnd(animator);
                bw4Var.b.d = 0.0f;
                bw4Var.e0 = null;
                bw4Var.j(bw4Var.M);
                break;
            default:
                super.onAnimationEnd(animator);
                bw4Var.b.d = 0.0f;
                bw4Var.e0 = null;
                bw4Var.j(bw4Var.M);
                break;
        }
    }
}
