// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class zx8 implements x25, g25 {
    public final jm0 a;

    public zx8(jm0 jm0Var) {
        this.a = jm0Var;
    }

    @Override // g25
    public final int a() {
        return ((g25) b()).a();
    }

    public final x25 b() {
        w25 f = f25.f();
        boolean z = f.a;
        jm0 jm0Var = this.a;
        return !z ? jm0Var.c : (!f.b || Build.VERSION.SDK_INT < 33) ? jm0Var.b : jm0Var.a;
    }

    @Override // g25
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((g25) b()).d(f, f2, i, canvas, rectF);
    }

    @Override // x25
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        b().e(f, f2, f3, f4, canvas);
    }

    @Override // g25
    public final int f() {
        return ((g25) b()).f();
    }

    @Override // g25
    public final int g() {
        return ((g25) b()).g();
    }

    @Override // g25
    public final boolean h() {
        x25 b = b();
        return (b instanceof g25) && ((g25) b).h();
    }
}
