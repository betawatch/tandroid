// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w89 implements va5, ea5 {
    public final go0 a;

    public w89(go0 go0Var) {
        this.a = go0Var;
    }

    @Override // ea5
    public final int a() {
        return ((ea5) b()).a();
    }

    public final va5 b() {
        ua5 f = da5.f();
        boolean z = f.a;
        go0 go0Var = this.a;
        return !z ? go0Var.c : (!f.b || Build.VERSION.SDK_INT < 33) ? go0Var.b : go0Var.a;
    }

    @Override // ea5
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((ea5) b()).d(f, f2, i, canvas, rectF);
    }

    @Override // ea5
    public final int f() {
        return ((ea5) b()).f();
    }

    @Override // ea5
    public final int g() {
        return ((ea5) b()).g();
    }

    @Override // va5
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        b().h(f, f2, f3, f4, canvas);
    }

    @Override // ea5
    public final boolean i() {
        va5 b = b();
        return (b instanceof ea5) && ((ea5) b).i();
    }
}
