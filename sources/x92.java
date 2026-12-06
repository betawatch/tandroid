// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class x92 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y92 b;

    public /* synthetic */ x92(y92 y92Var, byte b) {
        this.a = b;
        this.b = y92Var;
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
        y92 y92Var = this.b;
        switch (b) {
            case 0:
                if (y92Var.R == animator) {
                    y92Var.getSubtitleTextView().setVisibility(4);
                    y92Var.R = null;
                    break;
                }
                break;
            default:
                y92Var.R = null;
                break;
        }
    }
}
