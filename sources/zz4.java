// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class zz4 implements Cloneable {
    public final b05 a;
    public b05 b;

    public zz4(b05 b05Var) {
        this.a = b05Var;
        if (b05Var.g()) {
            ji6.l("Default instance must be immutable.");
            throw null;
        }
        this.b = b05Var.i();
    }

    public final b05 a() {
        b05 b = b();
        b.getClass();
        if (b05.f(b, true)) {
            return b;
        }
        throw new i4f();
    }

    public final b05 b() {
        boolean g = this.b.g();
        b05 b05Var = this.b;
        if (!g) {
            return b05Var;
        }
        b05Var.getClass();
        f59 f59Var = f59.c;
        f59Var.getClass();
        f59Var.a(b05Var.getClass()).c(b05Var);
        b05Var.h();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        b05 i = this.a.i();
        b05 b05Var = this.b;
        f59 f59Var = f59.c;
        f59Var.getClass();
        f59Var.a(i.getClass()).b(i, b05Var);
        this.b = i;
    }

    public final Object clone() {
        zz4 zz4Var = (zz4) this.a.c(5);
        zz4Var.b = b();
        return zz4Var;
    }
}
