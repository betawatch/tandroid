// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wi5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ xi5 c;

    public /* synthetic */ wi5(xi5 xi5Var, boolean z, byte b) {
        this.a = b;
        this.c = xi5Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        iw1 iw1Var;
        su suVar;
        byte b = this.a;
        boolean z = this.b;
        xi5 xi5Var = this.c;
        switch (b) {
            case 0:
                f = z ? 1.0f : 0.0f;
                xi5Var.x = f;
                xi5Var.e.setTranslationY(f * pl.M(48.0f));
                xi5Var.e.setPadding(0, 0, 0, (int) (xi5Var.x * pl.M(48.0f)));
                break;
            default:
                f = z ? 1.0f : 0.0f;
                xi5Var.F = f;
                xi5Var.n.setScaleX(pl.T1(0.95f, 1.0f, f));
                xi5Var.n.setScaleY(pl.T1(0.95f, 1.0f, xi5Var.F));
                js1 js1Var = xi5Var.f;
                if (js1Var != null && (iw1Var = js1Var.a) != null && (suVar = iw1Var.a4) != null) {
                    suVar.setScaleX(pl.T1(1.0f, 0.95f, xi5Var.F));
                    xi5Var.f.a.a4.setScaleY(pl.T1(1.0f, 0.95f, xi5Var.F));
                }
                xi5Var.h.setAlpha(xi5Var.F);
                if (!z) {
                    xi5Var.h.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
