// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class z38 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m48 b;

    public /* synthetic */ z38(m48 m48Var, byte b) {
        this.a = b;
        this.b = m48Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m48 m48Var = this.b;
        switch (b) {
            case 0:
                m48Var.B1 = 0.0f;
                m48Var.z1.setAlpha(1.0f);
                m48Var.z1.setVisibility(8);
                m48Var.z1.k();
                break;
            case 1:
                m48Var.T1.setTranslationY(0.0f);
                break;
            default:
                m48Var.W1 = false;
                m48Var.T1.setTranslationY(0.0f);
                m48Var.n0();
                break;
        }
    }
}
