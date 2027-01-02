// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vff extends cu9 {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vff(iw2 iw2Var, uw2 uw2Var) {
        super(iw2Var, uw2Var.get(r0) == null ? uw2Var.plus(r0) : uw2Var);
        wff wffVar = wff.a;
        this.f = new ThreadLocal();
        if (iw2Var.getContext().get(fh5.b) instanceof xw2) {
            return;
        }
        Object c = arg.c(uw2Var, null);
        arg.a(uw2Var, c);
        T(uw2Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(uw2 uw2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new e18(uw2Var, obj));
    }

    @Override // cu9, jx5
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            e18 e18Var = (e18) this.f.get();
            if (e18Var != null) {
                arg.a((uw2) e18Var.a, e18Var.b);
            }
            this.f.remove();
        }
        Object a = pph.a(obj);
        iw2 iw2Var = this.e;
        uw2 context = iw2Var.getContext();
        Object c = arg.c(context, null);
        vff c2 = c != arg.a ? oqh.c(iw2Var, context, c) : null;
        try {
            this.e.resumeWith(a);
            if (c2 == null || c2.S()) {
                arg.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                arg.a(context, c);
            }
            throw th;
        }
    }
}
