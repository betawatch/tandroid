// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class zx4 implements Cloneable {
    public final by4 a;
    public by4 b;

    public zx4(by4 by4Var) {
        this.a = by4Var;
        if (by4Var.g()) {
            zf6.i("Default instance must be immutable.");
            throw null;
        }
        this.b = by4Var.i();
    }

    public final by4 a() {
        by4 b = b();
        b.getClass();
        if (by4.f(b, true)) {
            return b;
        }
        throw new ugc();
    }

    public final by4 b() {
        boolean g = this.b.g();
        by4 by4Var = this.b;
        if (!g) {
            return by4Var;
        }
        by4Var.getClass();
        f39 f39Var = f39.c;
        f39Var.getClass();
        f39Var.a(by4Var.getClass()).c(by4Var);
        by4Var.h();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        by4 i = this.a.i();
        by4 by4Var = this.b;
        f39 f39Var = f39.c;
        f39Var.getClass();
        f39Var.a(i.getClass()).b(i, by4Var);
        this.b = i;
    }

    public final Object clone() {
        zx4 zx4Var = (zx4) this.a.c(5);
        zx4Var.b = b();
        return zx4Var;
    }
}
