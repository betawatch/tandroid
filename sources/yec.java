// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class yec extends tz9 {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yec(wy2 wy2Var, jz2 jz2Var) {
        super(wy2Var, jz2Var.get(r0) == null ? jz2Var.plus(r0) : jz2Var);
        zec zecVar = zec.a;
        this.f = new ThreadLocal();
        if (wy2Var.getContext().get(gl2.b) instanceof mz2) {
            return;
        }
        Object c = xod.c(jz2Var, null);
        xod.a(jz2Var, c);
        T(jz2Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(jz2 jz2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new q28(jz2Var, obj));
    }

    @Override // tz9, pz5
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            q28 q28Var = (q28) this.f.get();
            if (q28Var != null) {
                xod.a((jz2) q28Var.a, q28Var.b);
            }
            this.f.remove();
        }
        Object a = m5e.a(obj);
        wy2 wy2Var = this.e;
        jz2 context = wy2Var.getContext();
        Object c = xod.c(context, null);
        yec c2 = c != xod.a ? pke.c(wy2Var, context, c) : null;
        try {
            this.e.resumeWith(a);
            if (c2 == null || c2.S()) {
                xod.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                xod.a(context, c);
            }
            throw th;
        }
    }
}
