// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wbe extends gba {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wbe(o13 o13Var, b23 b23Var) {
        super(o13Var, b23Var.get(r0) == null ? b23Var.plus(r0) : b23Var);
        xbe xbeVar = xbe.a;
        this.f = new ThreadLocal();
        if (o13Var.getContext().get(qr5.a) instanceof e23) {
            return;
        }
        Object c = bof.c(b23Var, null);
        bof.a(b23Var, c);
        T(b23Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(b23 b23Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new gd8(b23Var, obj));
    }

    @Override // gba, l86
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            gd8 gd8Var = (gd8) this.f.get();
            if (gd8Var != null) {
                bof.a((b23) gd8Var.a, gd8Var.b);
            }
            this.f.remove();
        }
        Object a = xjg.a(obj);
        o13 o13Var = this.e;
        b23 context = o13Var.getContext();
        Object c = bof.c(context, null);
        wbe c2 = c != bof.a ? hlg.c(o13Var, context, c) : null;
        try {
            this.e.resumeWith(a);
            if (c2 == null || c2.S()) {
                bof.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                bof.a(context, c);
            }
            throw th;
        }
    }
}
