// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vsc extends nba {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vsc(v13 v13Var, i23 i23Var) {
        super(v13Var, i23Var.get(r0) == null ? i23Var.plus(r0) : i23Var);
        wsc wscVar = wsc.a;
        this.f = new ThreadLocal();
        if (v13Var.getContext().get(xr5.a) instanceof l23) {
            return;
        }
        Object c = y4e.c(i23Var, null);
        y4e.a(i23Var, c);
        T(i23Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(i23 i23Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new ld8(i23Var, obj));
    }

    @Override // nba, s86
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            ld8 ld8Var = (ld8) this.f.get();
            if (ld8Var != null) {
                y4e.a((i23) ld8Var.a, ld8Var.b);
            }
            this.f.remove();
        }
        Object a = s0f.a(obj);
        v13 v13Var = this.e;
        i23 context = v13Var.getContext();
        Object c = y4e.c(context, null);
        vsc c2 = c != y4e.a ? w1f.c(v13Var, context, c) : null;
        try {
            this.e.resumeWith(a);
            if (c2 == null || c2.S()) {
                y4e.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                y4e.a(context, c);
            }
            throw th;
        }
    }
}
