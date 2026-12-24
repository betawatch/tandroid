// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class vlc extends d5a {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vlc(nz2 nz2Var, a03 a03Var) {
        super(nz2Var, a03Var.get(r0) == null ? a03Var.plus(r0) : a03Var);
        wlc wlcVar = wlc.a;
        this.f = new ThreadLocal();
        if (nz2Var.getContext().get(bm2.b) instanceof d03) {
            return;
        }
        Object c = qwd.c(a03Var, null);
        qwd.a(a03Var, c);
        T(a03Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(a03 a03Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new z78(a03Var, obj));
    }

    @Override // d5a, t26
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            z78 z78Var = (z78) this.f.get();
            if (z78Var != null) {
                qwd.a((a03) z78Var.a, z78Var.b);
            }
            this.f.remove();
        }
        Object a = ade.a(obj);
        nz2 nz2Var = this.e;
        a03 context = nz2Var.getContext();
        Object c = qwd.c(context, null);
        vlc c2 = c != qwd.a ? ese.c(nz2Var, context, c) : null;
        try {
            this.e.resumeWith(a);
            if (c2 == null || c2.S()) {
                qwd.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                qwd.a(context, c);
            }
            throw th;
        }
    }
}
