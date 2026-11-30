// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vr4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wr4 b;

    public /* synthetic */ vr4(wr4 wr4Var, byte b) {
        this.a = b;
        this.b = wr4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wr4 wr4Var = this.b;
        switch (b) {
            case 0:
                lq7.f(wr4Var.r.a).j(wr4Var.f);
                wr4Var.requestLayout();
                break;
            default:
                wr4Var.d = null;
                wr4Var.a = null;
                wr4Var.b = false;
                break;
        }
    }
}
