// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vr5 extends AnimatorListenerAdapter {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ wr5 e;

    public vr5(wr5 wr5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = wr5Var;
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
        this.e.a.b.l = cn.V1(this.b, this.c, 1.0f);
        g25 g25Var = this.e.a.b;
        g25Var.f = (f * 360.0f * (this.d ? 1 : -1)) + g25Var.f;
        this.e.a.b.b();
        wr5 wr5Var = this.e;
        wr5Var.a(wr5Var.a.b.l);
        this.e.a.j(750L);
    }
}
