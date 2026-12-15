// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class vy4 implements Cloneable {
    public final xy4 a;
    public xy4 b;

    public vy4(xy4 xy4Var) {
        this.a = xy4Var;
        if (xy4Var.g()) {
            ei6.j("Default instance must be immutable.");
            throw null;
        }
        this.b = xy4Var.i();
    }

    public final xy4 a() {
        xy4 b = b();
        b.getClass();
        if (xy4.f(b, true)) {
            return b;
        }
        throw new ejc();
    }

    public final xy4 b() {
        boolean g = this.b.g();
        xy4 xy4Var = this.b;
        if (!g) {
            return xy4Var;
        }
        xy4Var.getClass();
        q59 q59Var = q59.c;
        q59Var.getClass();
        q59Var.a(xy4Var.getClass()).c(xy4Var);
        xy4Var.h();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        xy4 i = this.a.i();
        xy4 xy4Var = this.b;
        q59 q59Var = q59.c;
        q59Var.getClass();
        q59Var.a(i.getClass()).b(i, xy4Var);
        this.b = i;
    }

    public final Object clone() {
        vy4 vy4Var = (vy4) this.a.c(5);
        vy4Var.b = b();
        return vy4Var;
    }
}
