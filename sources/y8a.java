// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class y8a extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ x8a b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ x8a e;
    public final /* synthetic */ a9a f;

    public y8a(a9a a9aVar, boolean z, x8a x8aVar, boolean[] zArr, boolean z2, x8a x8aVar2) {
        this.f = a9aVar;
        this.a = z;
        this.b = x8aVar;
        this.c = zArr;
        this.d = z2;
        this.e = x8aVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        x8a x8aVar;
        a9a a9aVar = this.f;
        u76 u76Var = a9aVar.s;
        boolean z = this.a;
        float f = z ? 1.0f : 0.0f;
        a9aVar.J = f;
        am.Z1(a9aVar.c, a9aVar.d, f, a9aVar.e);
        u76Var.invalidate();
        if (!z) {
            a9aVar.w.setAlpha(a9aVar.J);
        }
        if (a9aVar.J < 0.5f && !z && (x8aVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                x8aVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                a9aVar.a.b = false;
                a9aVar.Q.i0.invalidate();
            }
            ru7.e().k(ru7.m1, 4);
        }
        a9aVar.L = null;
        u76Var.invalidate();
        x8a x8aVar2 = this.e;
        if (x8aVar2 != null) {
            x8aVar2.run();
        }
    }
}
