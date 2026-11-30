// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v56 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w56 b;
    public final /* synthetic */ x56 c;

    public /* synthetic */ v56(x56 x56Var, w56 w56Var, byte b) {
        this.a = b;
        this.c = x56Var;
        this.b = w56Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x56 x56Var = this.c;
        w56 w56Var = this.b;
        switch (b) {
            case 0:
                w56Var.f = null;
                x56Var.a();
                break;
            default:
                w56Var.f = null;
                x56Var.a();
                break;
        }
    }
}
