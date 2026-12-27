// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class v99 implements wa5, fa5 {
    public final go0 a;

    public v99(go0 go0Var) {
        this.a = go0Var;
    }

    @Override // fa5
    public final int a() {
        return ((fa5) b()).a();
    }

    public final wa5 b() {
        va5 f = ea5.f();
        boolean z = f.a;
        go0 go0Var = this.a;
        return !z ? go0Var.c : (!f.b || Build.VERSION.SDK_INT < 33) ? go0Var.b : go0Var.a;
    }

    @Override // fa5
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((fa5) b()).d(f, f2, i, canvas, rectF);
    }

    @Override // fa5
    public final int f() {
        return ((fa5) b()).f();
    }

    @Override // fa5
    public final int g() {
        return ((fa5) b()).g();
    }

    @Override // wa5
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        b().h(f, f2, f3, f4, canvas);
    }

    @Override // fa5
    public final boolean i() {
        wa5 b = b();
        return (b instanceof fa5) && ((fa5) b).i();
    }
}
