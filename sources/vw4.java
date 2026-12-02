// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class vw4 implements Cloneable {
    public final xw4 a;
    public xw4 b;

    public vw4(xw4 xw4Var) {
        this.a = xw4Var;
        if (xw4Var.g()) {
            te6.i("Default instance must be immutable.");
            throw null;
        }
        this.b = xw4Var.i();
    }

    public final xw4 a() {
        xw4 b = b();
        b.getClass();
        if (xw4.f(b, true)) {
            return b;
        }
        throw new kec();
    }

    public final xw4 b() {
        boolean g = this.b.g();
        xw4 xw4Var = this.b;
        if (!g) {
            return xw4Var;
        }
        xw4Var.getClass();
        h19 h19Var = h19.c;
        h19Var.getClass();
        h19Var.a(xw4Var.getClass()).c(xw4Var);
        xw4Var.h();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        xw4 i = this.a.i();
        xw4 xw4Var = this.b;
        h19 h19Var = h19.c;
        h19Var.getClass();
        h19Var.a(i.getClass()).b(i, xw4Var);
        this.b = i;
    }

    public final Object clone() {
        vw4 vw4Var = (vw4) this.a.c(5);
        vw4Var.b = b();
        return vw4Var;
    }
}
