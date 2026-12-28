// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xl5 extends AnimatorListenerAdapter {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ yl5 e;

    public xl5(yl5 yl5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = yl5Var;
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
        this.e.a.b.l = nm.V1(this.b, this.c, 1.0f);
        ay4 ay4Var = this.e.a.b;
        ay4Var.f = (f * 360.0f * (this.d ? 1 : -1)) + ay4Var.f;
        this.e.a.b.b();
        yl5 yl5Var = this.e;
        yl5Var.a(yl5Var.a.b.l);
        this.e.a.j(750L);
    }
}
