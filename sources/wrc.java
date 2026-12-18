// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wrc extends zaa {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wrc(v03 v03Var, i13 i13Var) {
        super(v03Var, i13Var.get(r0) == null ? i13Var.plus(r0) : i13Var);
        xrc xrcVar = xrc.a;
        this.f = new ThreadLocal();
        if (v03Var.getContext().get(uq5.a) instanceof l13) {
            return;
        }
        Object c = r3e.c(i13Var, null);
        r3e.a(i13Var, c);
        T(i13Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(i13 i13Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new wc8(i13Var, obj));
    }

    @Override // zaa, n76
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            wc8 wc8Var = (wc8) this.f.get();
            if (wc8Var != null) {
                r3e.a((i13) wc8Var.a, wc8Var.b);
            }
            this.f.remove();
        }
        Object a = hze.a(obj);
        v03 v03Var = this.e;
        i13 context = v03Var.getContext();
        Object c = r3e.c(context, null);
        wrc c2 = c != r3e.a ? l0f.c(v03Var, context, c) : null;
        try {
            this.e.resumeWith(a);
            if (c2 == null || c2.S()) {
                r3e.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                r3e.a(context, c);
            }
            throw th;
        }
    }
}
