// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class wr7 implements iy5 {
    public final iy5 a;
    public final cba b;

    public wr7(iy5 iy5Var) {
        iy5Var.getClass();
        this.a = iy5Var;
        this.b = new cba(iy5Var.d());
    }

    @Override // iy5
    public final void b(c30 c30Var, Object obj) {
        if (obj != null) {
            c30Var.j(this.a, obj);
        } else {
            c30Var.g();
        }
    }

    @Override // iy5
    public final Object c(vnf vnfVar) {
        if (vnfVar.i()) {
            return vnfVar.l(this.a);
        }
        return null;
    }

    @Override // iy5
    public final bba d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && wr7.class == obj.getClass() && us5.a(this.a, ((wr7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
