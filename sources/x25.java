// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class x25 implements b45, k35 {
    public final int a;
    public final /* synthetic */ y25 b;

    public x25(y25 y25Var, int i) {
        this.b = y25Var;
        this.a = i;
    }

    @Override // k35
    public final int a() {
        boolean d = of4.d(this.a);
        y25 y25Var = this.b;
        return d ? y25Var.s : y25Var.q;
    }

    @Override // k35
    public final void e(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override // b45
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(f, f2, f3, f4, this.a, canvas);
    }

    @Override // k35
    public final int g() {
        boolean d = of4.d(this.a);
        y25 y25Var = this.b;
        return d ? y25Var.n : y25Var.m;
    }

    @Override // k35
    public final int h() {
        boolean d = of4.d(this.a);
        y25 y25Var = this.b;
        return d ? y25Var.r : y25Var.p;
    }

    @Override // k35
    public final boolean i() {
        return true;
    }
}
