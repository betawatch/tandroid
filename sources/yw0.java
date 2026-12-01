// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class yw0 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ dw0 c;
    public final /* synthetic */ ix0 d;

    public yw0(ix0 ix0Var, int i, int i2, dw0 dw0Var) {
        this.d = ix0Var;
        this.a = i;
        this.b = i2;
        this.c = dw0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = yn2.f(1.0f, this.a, this.b);
        ix0 ix0Var = this.d;
        ix0Var.S = f;
        ix0Var.i();
        hx0 hx0Var = ix0Var.f;
        hx0Var.invalidate();
        fx0 fx0Var = ix0Var.Y;
        fx0Var.setBackgroundColor(ix0Var.S);
        dw0 dw0Var = this.c;
        dw0Var.b(fx0Var, 1.0f);
        ix0Var.a = dw0Var.a(etb.zj);
        hx0Var.invalidate();
    }
}
