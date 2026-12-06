// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ve5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ af5 b;

    public /* synthetic */ ve5(af5 af5Var, byte b) {
        this.a = b;
        this.b = af5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        af5 af5Var = this.b;
        switch (b) {
            case 0:
                af5Var.b.setVisibility(8);
                af5Var.F = false;
                af5Var.G = 0.0f;
                break;
            default:
                af5Var.e.setVisibility(8);
                break;
        }
    }
}
