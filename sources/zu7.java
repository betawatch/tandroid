// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class zu7 implements d16 {
    public final d16 a;
    public final cea b;

    public zu7(d16 d16Var) {
        d16Var.getClass();
        this.a = d16Var;
        this.b = new cea(d16Var.d());
    }

    @Override // d16
    public final void b(z30 z30Var, Object obj) {
        if (obj != null) {
            z30Var.j(this.a, obj);
        } else {
            z30Var.g();
        }
    }

    @Override // d16
    public final Object c(qrf qrfVar) {
        if (qrfVar.i()) {
            return qrfVar.l(this.a);
        }
        return null;
    }

    @Override // d16
    public final bea d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && zu7.class == obj.getClass() && pv5.a(this.a, ((zu7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
