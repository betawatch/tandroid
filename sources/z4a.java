// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class z4a extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ y4a b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ y4a e;
    public final /* synthetic */ b5a f;

    public z4a(b5a b5aVar, boolean z, y4a y4aVar, boolean[] zArr, boolean z2, y4a y4aVar2) {
        this.f = b5aVar;
        this.a = z;
        this.b = y4aVar;
        this.c = zArr;
        this.d = z2;
        this.e = y4aVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        y4a y4aVar;
        b5a b5aVar = this.f;
        i46 i46Var = b5aVar.s;
        boolean z = this.a;
        float f = z ? 1.0f : 0.0f;
        b5aVar.J = f;
        hl.X1(b5aVar.c, b5aVar.d, f, b5aVar.e);
        i46Var.invalidate();
        if (!z) {
            b5aVar.w.setAlpha(b5aVar.J);
        }
        if (b5aVar.J < 0.5f && !z && (y4aVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                y4aVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                b5aVar.a.b = false;
                b5aVar.Q.i0.invalidate();
            }
            lq7.e().k(lq7.k1, 4);
        }
        b5aVar.L = null;
        i46Var.invalidate();
        y4a y4aVar2 = this.e;
        if (y4aVar2 != null) {
            y4aVar2.run();
        }
    }
}
