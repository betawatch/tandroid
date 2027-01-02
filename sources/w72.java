// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w72 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x72 b;

    public /* synthetic */ w72(x72 x72Var, byte b) {
        this.a = b;
        this.b = x72Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                this.b.U = null;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x72 x72Var = this.b;
        switch (b) {
            case 0:
                if (x72Var.U == animator) {
                    x72Var.getSubtitleTextView().setVisibility(4);
                    x72Var.U = null;
                    break;
                }
                break;
            default:
                x72Var.U = null;
                break;
        }
    }
}
