// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class xv4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aw4 b;

    public /* synthetic */ xv4(aw4 aw4Var, byte b) {
        this.a = b;
        this.b = aw4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        aw4 aw4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                aw4Var.b.d = 0.0f;
                aw4Var.e0 = null;
                aw4Var.j(aw4Var.M);
                break;
            case 1:
                super.onAnimationEnd(animator);
                aw4Var.b.d = 0.0f;
                aw4Var.e0 = null;
                aw4Var.j(aw4Var.M);
                break;
            case 2:
                super.onAnimationEnd(animator);
                aw4Var.b.d = 0.0f;
                aw4Var.e0 = null;
                aw4Var.j(aw4Var.M);
                break;
            default:
                super.onAnimationEnd(animator);
                aw4Var.b.d = 0.0f;
                aw4Var.e0 = null;
                aw4Var.j(aw4Var.M);
                break;
        }
    }
}
