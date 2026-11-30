// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class wcc extends ay9 {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wcc(kx2 kx2Var, xx2 xx2Var) {
        super(kx2Var, xx2Var.get(r0) == null ? xx2Var.plus(r0) : xx2Var);
        xcc xccVar = xcc.a;
        this.f = new ThreadLocal();
        if (kx2Var.getContext().get(ak2.b) instanceof ay2) {
            return;
        }
        Object c = smd.c(xx2Var, null);
        smd.a(xx2Var, c);
        T(xx2Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(xx2 xx2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new v08(xx2Var, obj));
    }

    @Override // ay9, wx5
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            v08 v08Var = (v08) this.f.get();
            if (v08Var != null) {
                smd.a((xx2) v08Var.a, v08Var.b);
            }
            this.f.remove();
        }
        Object a = d3e.a(obj);
        kx2 kx2Var = this.e;
        xx2 context = kx2Var.getContext();
        Object c = smd.c(context, null);
        wcc c2 = c != smd.a ? iie.c(kx2Var, context, c) : null;
        try {
            this.e.resumeWith(a);
            if (c2 == null || c2.S()) {
                smd.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                smd.a(context, c);
            }
            throw th;
        }
    }
}
