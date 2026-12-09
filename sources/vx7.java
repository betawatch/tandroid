// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class vx7 implements x26 {
    public final x26 a;
    public final pga b;

    public vx7(x26 x26Var) {
        x26Var.getClass();
        this.a = x26Var;
        this.b = new pga(x26Var.d());
    }

    @Override // x26
    public final void b(k40 k40Var, Object obj) {
        if (obj != null) {
            k40Var.j(this.a, obj);
        } else {
            k40Var.g();
        }
    }

    @Override // x26
    public final Object c(duf dufVar) {
        if (dufVar.i()) {
            return dufVar.l(this.a);
        }
        return null;
    }

    @Override // x26
    public final oga d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && vx7.class == obj.getClass() && hx5.a(this.a, ((vx7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
