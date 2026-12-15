// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wl5 extends AnimatorListenerAdapter {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ xl5 e;

    public wl5(xl5 xl5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = xl5Var;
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
        this.e.a.b.l = bm.U1(this.b, this.c, 1.0f);
        zw4 zw4Var = this.e.a.b;
        zw4Var.f = (f * 360.0f * (this.d ? 1 : -1)) + zw4Var.f;
        this.e.a.b.b();
        xl5 xl5Var = this.e;
        xl5Var.a(xl5Var.a.b.l);
        this.e.a.j(750L);
    }
}
