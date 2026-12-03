// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class yec extends tz9 {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yec(xy2 xy2Var, kz2 kz2Var) {
        super(xy2Var, kz2Var.get(r0) == null ? kz2Var.plus(r0) : kz2Var);
        zec zecVar = zec.a;
        this.f = new ThreadLocal();
        if (xy2Var.getContext().get(hl2.b) instanceof nz2) {
            return;
        }
        Object c = wod.c(kz2Var, null);
        wod.a(kz2Var, c);
        T(kz2Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(kz2 kz2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new q28(kz2Var, obj));
    }

    @Override // tz9, qz5
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            q28 q28Var = (q28) this.f.get();
            if (q28Var != null) {
                wod.a((kz2) q28Var.a, q28Var.b);
            }
            this.f.remove();
        }
        Object a = l5e.a(obj);
        xy2 xy2Var = this.e;
        kz2 context = xy2Var.getContext();
        Object c = wod.c(context, null);
        yec c2 = c != wod.a ? oke.c(xy2Var, context, c) : null;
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
