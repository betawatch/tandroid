// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class wic extends d3a {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wic(qz2 qz2Var, d03 d03Var) {
        super(qz2Var, d03Var.get(r0) == null ? d03Var.plus(r0) : d03Var);
        xic xicVar = xic.a;
        this.f = new ThreadLocal();
        if (qz2Var.getContext().get(bm2.b) instanceof g03) {
            return;
        }
        Object c = usd.c(d03Var, null);
        usd.a(d03Var, c);
        T(d03Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(d03 d03Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new c68(d03Var, obj));
    }

    @Override // d3a, d26
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            c68 c68Var = (c68) this.f.get();
            if (c68Var != null) {
                usd.a((d03) c68Var.a, c68Var.b);
            }
            this.f.remove();
        }
        Object a = r9e.a(obj);
        qz2 qz2Var = this.e;
        d03 context = qz2Var.getContext();
        Object c = usd.c(context, null);
        wic c2 = c != usd.a ? toe.c(qz2Var, context, c) : null;
        try {
            this.e.resumeWith(a);
            if (c2 == null || c2.S()) {
                usd.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                usd.a(context, c);
            }
            throw th;
        }
    }
}
