// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class z99 implements cb5, la5 {
    public final ko0 a;

    public z99(ko0 ko0Var) {
        this.a = ko0Var;
    }

    @Override // la5
    public final int a() {
        return ((la5) b()).a();
    }

    public final cb5 b() {
        bb5 f = ka5.f();
        boolean z = f.a;
        ko0 ko0Var = this.a;
        return !z ? ko0Var.c : (!f.b || Build.VERSION.SDK_INT < 33) ? ko0Var.b : ko0Var.a;
    }

    @Override // la5
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((la5) b()).d(f, f2, i, canvas, rectF);
    }

    @Override // la5
    public final int e() {
        return ((la5) b()).e();
    }

    @Override // la5
    public final int g() {
        return ((la5) b()).g();
    }

    @Override // cb5
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        b().h(f, f2, f3, f4, canvas);
    }

    @Override // la5
    public final boolean i() {
        cb5 b = b();
        return (b instanceof la5) && ((la5) b).i();
    }
}
