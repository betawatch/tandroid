// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class z38 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a48 b;

    public /* synthetic */ z38(a48 a48Var, byte b) {
        this.a = b;
        this.b = a48Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a48 a48Var = this.b;
        switch (b) {
            case 0:
                a48Var.K = null;
                a48Var.f.f(new ub7(this, (byte) 27));
                break;
            default:
                a48Var.f.f(new ub7(this, (byte) 28));
                break;
        }
    }
}
