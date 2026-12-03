// default package

import java.io.Closeable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class zy9 implements c76, Closeable {
    public final String a;
    public final yy9 b;
    public boolean c;

    public zy9(String str, yy9 yy9Var) {
        this.a = str;
        this.b = yy9Var;
    }

    public final void a(ap apVar, x66 x66Var) {
        apVar.getClass();
        x66Var.getClass();
        if (this.c) {
            knb.g("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        x66Var.a(this);
        apVar.f(this.a, this.b.e);
    }

    @Override // c76
    public final void b(f76 f76Var, v66 v66Var) {
        if (v66Var == v66.ON_DESTROY) {
            this.c = false;
            f76Var.m().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
