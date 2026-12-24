// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class y92 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z92 b;

    public /* synthetic */ y92(z92 z92Var, byte b) {
        this.a = b;
        this.b = z92Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                this.b.R = null;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z92 z92Var = this.b;
        switch (b) {
            case 0:
                if (z92Var.R == animator) {
                    z92Var.getSubtitleTextView().setVisibility(4);
                    z92Var.R = null;
                    break;
                }
                break;
            default:
                z92Var.R = null;
                break;
        }
    }
}
