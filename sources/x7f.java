// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class x7f {
    public final h8f a;
    public r26[] b;

    public x7f() {
        this(new h8f());
    }

    public final void a() {
        r26[] r26VarArr = this.b;
        if (r26VarArr != null) {
            r26 r26Var = r26VarArr[0];
            r26 r26Var2 = r26VarArr[1];
            h8f h8fVar = this.a;
            if (r26Var2 == null) {
                r26Var2 = h8fVar.a.f(2);
            }
            if (r26Var == null) {
                r26Var = h8fVar.a.f(1);
            }
            h(r26.a(r26Var, r26Var2));
            r26 r26Var3 = this.b[x9h.a(16)];
            if (r26Var3 != null) {
                g(r26Var3);
            }
            r26 r26Var4 = this.b[x9h.a(32)];
            if (r26Var4 != null) {
                e(r26Var4);
            }
            r26 r26Var5 = this.b[x9h.a(64)];
            if (r26Var5 != null) {
                i(r26Var5);
            }
        }
    }

    public abstract h8f b();

    public void c(int i, r26 r26Var) {
        if (this.b == null) {
            this.b = new r26[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[x9h.a(i2)] = r26Var;
            }
        }
    }

    public void d(int i, r26 r26Var) {
        if (i != 8) {
            return;
        }
        no6.j("Ignoring visibility inset not available for IME");
    }

    public abstract void f(r26 r26Var);

    public abstract void h(r26 r26Var);

    public x7f(h8f h8fVar) {
        this.a = h8fVar;
    }

    public void e(r26 r26Var) {
    }

    public void g(r26 r26Var) {
    }

    public void i(r26 r26Var) {
    }

    public void j(int i, boolean z) {
    }
}
