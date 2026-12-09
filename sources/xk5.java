// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xk5 extends AnimatorListenerAdapter {
    public final /* synthetic */ float[] a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ yk5 e;

    public xk5(yk5 yk5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = yk5Var;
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
        jw4 jw4Var = this.e.a.b;
        jw4Var.f = (f * 360.0f * (this.d ? 1 : -1)) + jw4Var.f;
        this.e.a.b.b();
        yk5 yk5Var = this.e;
        yk5Var.a(yk5Var.a.b.l);
        this.e.a.j(750L);
    }
}
