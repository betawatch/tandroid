// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class w95 implements ab5, ja5 {
    public final int a;
    public final /* synthetic */ x95 b;

    public w95(x95 x95Var, int i) {
        this.b = x95Var;
        this.a = i;
    }

    @Override // ja5
    public final int a() {
        boolean e = pl4.e(this.a);
        x95 x95Var = this.b;
        return e ? x95Var.s : x95Var.q;
    }

    @Override // ja5
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override // ja5
    public final int e() {
        boolean e = pl4.e(this.a);
        x95 x95Var = this.b;
        return e ? x95Var.n : x95Var.m;
    }

    @Override // ja5
    public final int g() {
        boolean e = pl4.e(this.a);
        x95 x95Var = this.b;
        return e ? x95Var.r : x95Var.p;
    }

    @Override // ab5
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(f, f2, f3, f4, this.a, canvas);
    }

    @Override // ja5
    public final boolean i() {
        return true;
    }
}
