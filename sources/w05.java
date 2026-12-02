// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class w05 implements b25, k15 {
    public final int a;
    public final /* synthetic */ x05 b;

    public w05(x05 x05Var, int i) {
        this.b = x05Var;
        this.a = i;
    }

    @Override // k15
    public final int a() {
        boolean c = nf4.c(this.a);
        x05 x05Var = this.b;
        return c ? x05Var.s : x05Var.q;
    }

    @Override // k15
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override // b25
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(canvas, this.a, f, f2, f3, f4);
    }

    @Override // k15
    public final int f() {
        boolean c = nf4.c(this.a);
        x05 x05Var = this.b;
        return c ? x05Var.n : x05Var.m;
    }

    @Override // k15
    public final int g() {
        boolean c = nf4.c(this.a);
        x05 x05Var = this.b;
        return c ? x05Var.r : x05Var.p;
    }

    @Override // k15
    public final boolean h() {
        return true;
    }
}
