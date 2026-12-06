// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yt4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zt4 b;

    public /* synthetic */ yt4(zt4 zt4Var, byte b) {
        this.a = b;
        this.b = zt4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zt4 zt4Var = this.b;
        switch (b) {
            case 0:
                yt7.f(zt4Var.r.a).j(zt4Var.f);
                zt4Var.requestLayout();
                break;
            default:
                zt4Var.d = null;
                zt4Var.a = null;
                zt4Var.b = false;
                break;
        }
    }
}
