// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yc0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kd0 b;

    public /* synthetic */ yc0(kd0 kd0Var, byte b) {
        this.a = b;
        this.b = kd0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kd0 kd0Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                kd0Var.f = false;
                break;
            default:
                kd0Var.x0(false, kd0Var.J ? 1.0f : 0.0f);
                kd0Var.J = false;
                break;
        }
    }
}
