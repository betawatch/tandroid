// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zl5 extends AnimatorListenerAdapter {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ am5 e;

    public zl5(am5 am5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = am5Var;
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
        by4 by4Var = this.e.a.b;
        by4Var.f = (f * 360.0f * (this.d ? 1 : -1)) + by4Var.f;
        this.e.a.b.b();
        am5 am5Var = this.e;
        am5Var.a(am5Var.a.b.l);
        this.e.a.j(750L);
    }
}
