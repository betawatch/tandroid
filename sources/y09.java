// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class y09 implements q45, z35 {
    public final sm0 a;

    public y09(sm0 sm0Var) {
        this.a = sm0Var;
    }

    @Override // q45
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        b().J(f, f2, f3, f4, canvas);
    }

    @Override // z35
    public final int a() {
        return ((z35) b()).a();
    }

    public final q45 b() {
        p45 f = y35.f();
        boolean z = f.a;
        sm0 sm0Var = this.a;
        return !z ? sm0Var.c : (!f.b || Build.VERSION.SDK_INT < 33) ? sm0Var.b : sm0Var.a;
    }

    @Override // z35
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((z35) b()).d(f, f2, i, canvas, rectF);
    }

    @Override // z35
    public final int e() {
        return ((z35) b()).e();
    }

    @Override // z35
    public final int f() {
        return ((z35) b()).f();
    }

    @Override // z35
    public final boolean g() {
        q45 b = b();
        return (b instanceof z35) && ((z35) b).g();
    }
}
