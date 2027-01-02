// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z08 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a18 b;

    public /* synthetic */ z08(a18 a18Var, byte b) {
        this.a = b;
        this.b = a18Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a18 a18Var = this.b;
        switch (b) {
            case 0:
                a18Var.K = null;
                a18Var.f.f(new xp7(this, (byte) 9));
                break;
            default:
                a18Var.f.f(new xp7(this, (byte) 10));
                break;
        }
    }
}
