// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wb8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ic8 b;

    public /* synthetic */ wb8(ic8 ic8Var, byte b) {
        this.a = b;
        this.b = ic8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ic8 ic8Var = this.b;
        switch (b) {
            case 0:
                ic8Var.F1 = 0.0f;
                ic8Var.D1.setAlpha(1.0f);
                ic8Var.D1.setVisibility(8);
                ic8Var.D1.k();
                break;
            case 1:
                ic8Var.X1.setTranslationY(0.0f);
                break;
            default:
                ic8Var.a2 = false;
                ic8Var.X1.setTranslationY(0.0f);
                ic8Var.n0();
                break;
        }
    }
}
