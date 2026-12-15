// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class vx0 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ax0 c;
    public final /* synthetic */ fy0 d;

    public vx0(fy0 fy0Var, int i, int i2, ax0 ax0Var) {
        this.d = fy0Var;
        this.a = i;
        this.b = i2;
        this.c = ax0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int f = hp2.f(1.0f, this.a, this.b);
        fy0 fy0Var = this.d;
        fy0Var.S = f;
        fy0Var.h();
        ey0 ey0Var = fy0Var.f;
        ey0Var.invalidate();
        cy0 cy0Var = fy0Var.Y;
        cy0Var.setBackgroundColor(fy0Var.S);
        ax0 ax0Var = this.c;
        ax0Var.b(cy0Var, 1.0f);
        fy0Var.a = ax0Var.a(eyb.rj);
        ey0Var.invalidate();
    }
}
