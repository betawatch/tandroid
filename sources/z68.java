// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class z68 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l78 b;

    public /* synthetic */ z68(l78 l78Var, byte b) {
        this.a = b;
        this.b = l78Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l78 l78Var = this.b;
        switch (b) {
            case 0:
                l78Var.E1 = 0.0f;
                l78Var.C1.setAlpha(1.0f);
                l78Var.C1.setVisibility(8);
                l78Var.C1.k();
                break;
            case 1:
                l78Var.W1.setTranslationY(0.0f);
                break;
            default:
                l78Var.Z1 = false;
                l78Var.W1.setTranslationY(0.0f);
                l78Var.n0();
                break;
        }
    }
}
