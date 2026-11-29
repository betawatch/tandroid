// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class zy7 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mz7 b;

    public /* synthetic */ zy7(mz7 mz7Var, byte b) {
        this.a = b;
        this.b = mz7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mz7 mz7Var = this.b;
        switch (b) {
            case 0:
                mz7Var.R1 = 0.0f;
                mz7Var.P1.setAlpha(1.0f);
                mz7Var.P1.setVisibility(8);
                mz7Var.P1.k();
                break;
            case 1:
                mz7Var.j2.setTranslationY(0.0f);
                break;
            default:
                mz7Var.m2 = false;
                mz7Var.j2.setTranslationY(0.0f);
                mz7Var.t0();
                break;
        }
    }
}
