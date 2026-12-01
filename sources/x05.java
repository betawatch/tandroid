// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class x05 implements c25, l15 {
    public final int a;
    public final /* synthetic */ y05 b;

    public x05(y05 y05Var, int i) {
        this.b = y05Var;
        this.a = i;
    }

    @Override // l15
    public final int a() {
        boolean c = of4.c(this.a);
        y05 y05Var = this.b;
        return c ? y05Var.s : y05Var.q;
    }

    @Override // l15
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override // c25
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(canvas, this.a, f, f2, f3, f4);
    }

    @Override // l15
    public final int f() {
        boolean c = of4.c(this.a);
        y05 y05Var = this.b;
        return c ? y05Var.n : y05Var.m;
    }

    @Override // l15
    public final int g() {
        boolean c = of4.c(this.a);
        y05 y05Var = this.b;
        return c ? y05Var.r : y05Var.p;
    }

    @Override // l15
    public final boolean h() {
        return true;
    }
}
