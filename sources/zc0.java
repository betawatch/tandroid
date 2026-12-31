// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zc0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ld0 b;

    public /* synthetic */ zc0(ld0 ld0Var, byte b) {
        this.a = b;
        this.b = ld0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ld0 ld0Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ld0Var.f = false;
                break;
            default:
                ld0Var.w0(false, ld0Var.J ? 1.0f : 0.0f);
                ld0Var.J = false;
                break;
        }
    }
}
