// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class wff extends ky9 {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wff(hx2 hx2Var, ux2 ux2Var) {
        super(hx2Var, ux2Var.get(r0) == null ? ux2Var.plus(r0) : ux2Var);
        xff xffVar = xff.a;
        this.f = new ThreadLocal();
        if (hx2Var.getContext().get(bj5.b) instanceof xx2) {
            return;
        }
        Object c = hrg.c(ux2Var, null);
        hrg.a(ux2Var, c);
        T(ux2Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(ux2 ux2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new u38(ux2Var, obj));
    }

    @Override // ky9, lz5
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            u38 u38Var = (u38) this.f.get();
            if (u38Var != null) {
                hrg.a((ux2) u38Var.a, u38Var.b);
            }
            this.f.remove();
        }
        Object a = fph.a(obj);
        hx2 hx2Var = this.e;
        ux2 context = hx2Var.getContext();
        Object c = hrg.c(context, null);
        wff c2 = c != hrg.a ? sqh.c(hx2Var, context, c) : null;
        try {
            this.e.resumeWith(a);
            if (c2 == null || c2.S()) {
                hrg.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                hrg.a(context, c);
            }
            throw th;
        }
    }
}
