// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class y95 implements cb5, la5 {
    public final int a;
    public final /* synthetic */ z95 b;

    public y95(z95 z95Var, int i) {
        this.b = z95Var;
        this.a = i;
    }

    @Override // la5
    public final int a() {
        boolean e = rl4.e(this.a);
        z95 z95Var = this.b;
        return e ? z95Var.s : z95Var.q;
    }

    @Override // la5
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override // la5
    public final int e() {
        boolean e = rl4.e(this.a);
        z95 z95Var = this.b;
        return e ? z95Var.n : z95Var.m;
    }

    @Override // la5
    public final int g() {
        boolean e = rl4.e(this.a);
        z95 z95Var = this.b;
        return e ? z95Var.r : z95Var.p;
    }

    @Override // cb5
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(f, f2, f3, f4, this.a, canvas);
    }

    @Override // la5
    public final boolean i() {
        return true;
    }
}
