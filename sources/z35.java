// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class z35 implements Cloneable {
    public final b45 a;
    public b45 b;

    public z35(b45 b45Var) {
        this.a = b45Var;
        if (b45Var.g()) {
            no6.j("Default instance must be immutable.");
            throw null;
        }
        this.b = b45Var.i();
    }

    public final b45 a() {
        b45 b = b();
        b.getClass();
        if (b45.f(b, true)) {
            return b;
        }
        throw new ece();
    }

    public final b45 b() {
        boolean g = this.b.g();
        b45 b45Var = this.b;
        if (!g) {
            return b45Var;
        }
        b45Var.getClass();
        cd9 cd9Var = cd9.c;
        cd9Var.getClass();
        cd9Var.a(b45Var.getClass()).c(b45Var);
        b45Var.h();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        b45 i = this.a.i();
        b45 b45Var = this.b;
        cd9 cd9Var = cd9.c;
        cd9Var.getClass();
        cd9Var.a(i.getClass()).b(i, b45Var);
        this.b = i;
    }

    public final Object clone() {
        z35 z35Var = (z35) this.a.c(5);
        z35Var.b = b();
        return z35Var;
    }
}
