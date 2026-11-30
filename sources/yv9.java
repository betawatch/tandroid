// default package

import java.io.Closeable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class yv9 implements h46, Closeable {
    public final String a;
    public final xv9 b;
    public boolean c;

    public yv9(String str, xv9 xv9Var) {
        this.a = str;
        this.b = xv9Var;
    }

    public final void a(oo ooVar, c46 c46Var) {
        ooVar.getClass();
        c46Var.getClass();
        if (this.c) {
            wtb.i("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        c46Var.a(this);
        ooVar.f(this.a, this.b.e);
    }

    @Override // h46
    public final void b(k46 k46Var, a46 a46Var) {
        if (a46Var == a46.ON_DESTROY) {
            this.c = false;
            k46Var.m().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
