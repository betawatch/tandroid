// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class v4d extends y4d {
    public final WindowInsets.Builder c;

    public v4d(i5d i5dVar) {
        super(i5dVar);
        WindowInsets g = i5dVar.g();
        this.c = g != null ? xk1.i(g) : xk1.h();
    }

    @Override // y4d
    public i5d b() {
        a();
        i5d h = i5d.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // y4d
    public void d(lr5 lr5Var) {
        this.c.setMandatorySystemGestureInsets(lr5Var.d());
    }

    @Override // y4d
    public void e(lr5 lr5Var) {
        this.c.setStableInsets(lr5Var.d());
    }

    @Override // y4d
    public void f(lr5 lr5Var) {
        this.c.setSystemGestureInsets(lr5Var.d());
    }

    @Override // y4d
    public void g(lr5 lr5Var) {
        this.c.setSystemWindowInsets(lr5Var.d());
    }

    @Override // y4d
    public void h(lr5 lr5Var) {
        this.c.setTappableElementInsets(lr5Var.d());
    }

    public v4d() {
        this.c = xk1.h();
    }
}
