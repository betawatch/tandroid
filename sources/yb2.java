// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yb2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc2 b;

    public /* synthetic */ yb2(fc2 fc2Var, byte b) {
        this.a = b;
        this.b = fc2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fc2 fc2Var = this.b;
        switch (b) {
            case 0:
                fc2Var.Q5.O0 = true;
                fc2Var.invalidate();
                break;
            default:
                fc2Var.setSelectedBackgroundProgress(0.0f);
                break;
        }
    }
}
