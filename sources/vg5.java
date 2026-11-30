// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vg5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ wg5 c;

    public /* synthetic */ vg5(wg5 wg5Var, boolean z, byte b) {
        this.a = b;
        this.c = wg5Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        jv1 jv1Var;
        fu fuVar;
        byte b = this.a;
        boolean z = this.b;
        wg5 wg5Var = this.c;
        switch (b) {
            case 0:
                f = z ? 1.0f : 0.0f;
                wg5Var.x = f;
                wg5Var.e.setTranslationY(f * hl.M(48.0f));
                wg5Var.e.setPadding(0, 0, 0, (int) (wg5Var.x * hl.M(48.0f)));
                break;
            default:
                f = z ? 1.0f : 0.0f;
                wg5Var.F = f;
                wg5Var.n.setScaleX(hl.S1(0.95f, 1.0f, f));
                wg5Var.n.setScaleY(hl.S1(0.95f, 1.0f, wg5Var.F));
                lr1 lr1Var = wg5Var.f;
                if (lr1Var != null && (jv1Var = lr1Var.a) != null && (fuVar = jv1Var.a4) != null) {
                    fuVar.setScaleX(hl.S1(1.0f, 0.95f, wg5Var.F));
                    wg5Var.f.a.a4.setScaleY(hl.S1(1.0f, 0.95f, wg5Var.F));
                }
                wg5Var.h.setAlpha(wg5Var.F);
                if (!z) {
                    wg5Var.h.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
