// default package

import java.io.Closeable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class zy9 implements d76, Closeable {
    public final String a;
    public final yy9 b;
    public boolean c;

    public zy9(String str, yy9 yy9Var) {
        this.a = str;
        this.b = yy9Var;
    }

    public final void a(bp bpVar, y66 y66Var) {
        bpVar.getClass();
        y66Var.getClass();
        if (this.c) {
            knb.g("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        y66Var.a(this);
        bpVar.f(this.a, this.b.e);
    }

    @Override // d76
    public final void b(g76 g76Var, w66 w66Var) {
        if (w66Var == w66.ON_DESTROY) {
            this.c = false;
            g76Var.m().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
