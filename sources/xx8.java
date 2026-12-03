// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class xx8 implements v25, e25 {
    public final im0 a;

    public xx8(im0 im0Var) {
        this.a = im0Var;
    }

    @Override // e25
    public final int a() {
        return ((e25) b()).a();
    }

    public final v25 b() {
        u25 f = d25.f();
        boolean z = f.a;
        im0 im0Var = this.a;
        return !z ? im0Var.c : (!f.b || Build.VERSION.SDK_INT < 33) ? im0Var.b : im0Var.a;
    }

    @Override // e25
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((e25) b()).d(f, f2, i, canvas, rectF);
    }

    @Override // v25
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        b().e(f, f2, f3, f4, canvas);
    }

    @Override // e25
    public final int f() {
        return ((e25) b()).f();
    }

    @Override // e25
    public final int g() {
        return ((e25) b()).g();
    }

    @Override // e25
    public final boolean h() {
        v25 b = b();
        return (b instanceof e25) && ((e25) b).h();
    }
}
