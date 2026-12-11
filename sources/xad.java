// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class xad extends abd {
    public final WindowInsets.Builder c;

    public xad(kbd kbdVar) {
        super(kbdVar);
        WindowInsets g = kbdVar.g();
        this.c = g != null ? em1.i(g) : em1.h();
    }

    @Override // abd
    public kbd b() {
        a();
        kbd h = kbd.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // abd
    public void e(xv5 xv5Var) {
        this.c.setMandatorySystemGestureInsets(xv5Var.d());
    }

    @Override // abd
    public void f(xv5 xv5Var) {
        this.c.setStableInsets(xv5Var.d());
    }

    @Override // abd
    public void g(xv5 xv5Var) {
        this.c.setSystemGestureInsets(xv5Var.d());
    }

    @Override // abd
    public void h(xv5 xv5Var) {
        this.c.setSystemWindowInsets(xv5Var.d());
    }

    @Override // abd
    public void i(xv5 xv5Var) {
        this.c.setTappableElementInsets(xv5Var.d());
    }

    public xad() {
        this.c = em1.h();
    }
}
