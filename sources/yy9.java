// default package

import java.io.Closeable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class yy9 implements b76, Closeable {
    public final String a;
    public final xy9 b;
    public boolean c;

    public yy9(String str, xy9 xy9Var) {
        this.a = str;
        this.b = xy9Var;
    }

    public final void a(ap apVar, w66 w66Var) {
        apVar.getClass();
        w66Var.getClass();
        if (this.c) {
            jnb.g("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        w66Var.a(this);
        apVar.f(this.a, this.b.e);
    }

    @Override // b76
    public final void b(e76 e76Var, u66 u66Var) {
        if (u66Var == u66.ON_DESTROY) {
            this.c = false;
            e76Var.m().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
