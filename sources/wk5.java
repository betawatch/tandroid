// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wk5 extends AnimatorListenerAdapter {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ xk5 e;

    public wk5(xk5 xk5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = xk5Var;
        this.a = fArr;
        this.b = f;
        this.c = f2;
        this.d = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float[] fArr = this.a;
        float f = 1.0f - fArr[0];
        fArr[0] = 1.0f;
        this.e.a.b.l = am.U1(this.b, this.c, 1.0f);
        hw4 hw4Var = this.e.a.b;
        hw4Var.f = (f * 360.0f * (this.d ? 1 : -1)) + hw4Var.f;
        this.e.a.b.b();
        xk5 xk5Var = this.e;
        xk5Var.a(xk5Var.a.b.l);
        this.e.a.j(750L);
    }
}
