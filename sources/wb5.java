// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class wb5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fe5 b;
    public final /* synthetic */ ed5 c;

    public /* synthetic */ wb5(ed5 ed5Var, fe5 fe5Var, byte b) {
        this.a = b;
        this.c = ed5Var;
        this.b = fe5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ed5 ed5Var = this.c;
        fe5 fe5Var = this.b;
        switch (b) {
            case 0:
                if (fe5Var.getParent() != null) {
                    ed5Var.b.removeView(fe5Var);
                    break;
                }
                break;
            default:
                if (fe5Var.getParent() != null) {
                    ed5Var.b.removeView(fe5Var);
                    break;
                }
                break;
        }
    }
}
