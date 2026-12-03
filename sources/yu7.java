// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class yu7 implements c16 {
    public final c16 a;
    public final bea b;

    public yu7(c16 c16Var) {
        c16Var.getClass();
        this.a = c16Var;
        this.b = new bea(c16Var.d());
    }

    @Override // c16
    public final void b(z30 z30Var, Object obj) {
        if (obj != null) {
            z30Var.j(this.a, obj);
        } else {
            z30Var.g();
        }
    }

    @Override // c16
    public final Object c(prf prfVar) {
        if (prfVar.i()) {
            return prfVar.l(this.a);
        }
        return null;
    }

    @Override // c16
    public final aea d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && yu7.class == obj.getClass() && ov5.a(this.a, ((yu7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
