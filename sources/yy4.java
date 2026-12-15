// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class yy4 implements Cloneable {
    public final az4 a;
    public az4 b;

    public yy4(az4 az4Var) {
        this.a = az4Var;
        if (az4Var.g()) {
            hi6.j("Default instance must be immutable.");
            throw null;
        }
        this.b = az4Var.i();
    }

    public final az4 a() {
        az4 b = b();
        b.getClass();
        if (az4.f(b, true)) {
            return b;
        }
        throw new njc();
    }

    public final az4 b() {
        boolean g = this.b.g();
        az4 az4Var = this.b;
        if (!g) {
            return az4Var;
        }
        az4Var.getClass();
        u59 u59Var = u59.c;
        u59Var.getClass();
        u59Var.a(az4Var.getClass()).c(az4Var);
        az4Var.h();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        az4 i = this.a.i();
        az4 az4Var = this.b;
        u59 u59Var = u59.c;
        u59Var.getClass();
        u59Var.a(i.getClass()).b(i, az4Var);
        this.b = i;
    }

    public final Object clone() {
        yy4 yy4Var = (yy4) this.a.c(5);
        yy4Var.b = b();
        return yy4Var;
    }
}
