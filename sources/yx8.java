// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class yx8 implements w25, f25 {
    public final im0 a;

    public yx8(im0 im0Var) {
        this.a = im0Var;
    }

    @Override // f25
    public final int a() {
        return ((f25) b()).a();
    }

    public final w25 b() {
        v25 f = e25.f();
        boolean z = f.a;
        im0 im0Var = this.a;
        return !z ? im0Var.c : (!f.b || Build.VERSION.SDK_INT < 33) ? im0Var.b : im0Var.a;
    }

    @Override // f25
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((f25) b()).d(f, f2, i, canvas, rectF);
    }

    @Override // w25
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        b().e(f, f2, f3, f4, canvas);
    }

    @Override // f25
    public final int f() {
        return ((f25) b()).f();
    }

    @Override // f25
    public final int g() {
        return ((f25) b()).g();
    }

    @Override // f25
    public final boolean h() {
        w25 b = b();
        return (b instanceof f25) && ((f25) b).h();
    }
}
