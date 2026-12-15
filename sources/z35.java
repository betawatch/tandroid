// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class z35 implements d55, m45 {
    public final int a;
    public final /* synthetic */ a45 b;

    public z35(a45 a45Var, int i) {
        this.b = a45Var;
        this.a = i;
    }

    @Override // d55
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(canvas, this.a, f, f2, f3, f4);
    }

    @Override // m45
    public final int a() {
        boolean c = io4.c(this.a);
        a45 a45Var = this.b;
        return c ? a45Var.s : a45Var.q;
    }

    @Override // m45
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override // m45
    public final int e() {
        boolean c = io4.c(this.a);
        a45 a45Var = this.b;
        return c ? a45Var.n : a45Var.m;
    }

    @Override // m45
    public final int f() {
        boolean c = io4.c(this.a);
        a45 a45Var = this.b;
        return c ? a45Var.r : a45Var.p;
    }

    @Override // m45
    public final boolean g() {
        return true;
    }
}
