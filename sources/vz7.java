// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class vz7 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h08 b;

    public /* synthetic */ vz7(h08 h08Var, byte b) {
        this.a = b;
        this.b = h08Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        h08 h08Var = this.b;
        switch (b) {
            case 0:
                h08Var.R1 = 0.0f;
                h08Var.P1.setAlpha(1.0f);
                h08Var.P1.setVisibility(8);
                h08Var.P1.k();
                break;
            case 1:
                h08Var.j2.setTranslationY(0.0f);
                break;
            default:
                h08Var.m2 = false;
                h08Var.j2.setTranslationY(0.0f);
                h08Var.t0();
                break;
        }
    }
}
