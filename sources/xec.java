// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class xec extends sz9 {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xec(wy2 wy2Var, jz2 jz2Var) {
        super(wy2Var, jz2Var.get(r0) == null ? jz2Var.plus(r0) : jz2Var);
        yec yecVar = yec.a;
        this.f = new ThreadLocal();
        if (wy2Var.getContext().get(gl2.b) instanceof mz2) {
            return;
        }
        Object c = wod.c(jz2Var, null);
        wod.a(jz2Var, c);
        T(jz2Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(jz2 jz2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new p28(jz2Var, obj));
    }

    @Override // sz9, oz5
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            p28 p28Var = (p28) this.f.get();
            if (p28Var != null) {
                wod.a((jz2) p28Var.a, p28Var.b);
            }
            this.f.remove();
        }
        Object a = l5e.a(obj);
        wy2 wy2Var = this.e;
        jz2 context = wy2Var.getContext();
        Object c = wod.c(context, null);
        xec c2 = c != wod.a ? oke.c(wy2Var, context, c) : null;
        try {
            this.e.resumeWith(a);
            if (c2 == null || c2.S()) {
                wod.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                wod.a(context, c);
            }
            throw th;
        }
    }
}
