// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class z08 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l18 b;

    public /* synthetic */ z08(l18 l18Var, byte b) {
        this.a = b;
        this.b = l18Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l18 l18Var = this.b;
        switch (b) {
            case 0:
                l18Var.R1 = 0.0f;
                l18Var.P1.setAlpha(1.0f);
                l18Var.P1.setVisibility(8);
                l18Var.P1.k();
                break;
            case 1:
                l18Var.j2.setTranslationY(0.0f);
                break;
            default:
                l18Var.m2 = false;
                l18Var.j2.setTranslationY(0.0f);
                l18Var.t0();
                break;
        }
    }
}
