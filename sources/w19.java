// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class w19 implements g55, p45 {
    public final tm0 a;

    public w19(tm0 tm0Var) {
        this.a = tm0Var;
    }

    @Override // g55
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        b().J(f, f2, f3, f4, canvas);
    }

    @Override // p45
    public final int a() {
        return ((p45) b()).a();
    }

    public final g55 b() {
        f55 f = o45.f();
        boolean z = f.a;
        tm0 tm0Var = this.a;
        return !z ? tm0Var.c : (!f.b || Build.VERSION.SDK_INT < 33) ? tm0Var.b : tm0Var.a;
    }

    @Override // p45
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((p45) b()).d(f, f2, i, canvas, rectF);
    }

    @Override // p45
    public final int e() {
        return ((p45) b()).e();
    }

    @Override // p45
    public final int f() {
        return ((p45) b()).f();
    }

    @Override // p45
    public final boolean g() {
        g55 b = b();
        return (b instanceof p45) && ((p45) b).g();
    }
}
