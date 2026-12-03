// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class zu7 implements e16 {
    public final e16 a;
    public final cea b;

    public zu7(e16 e16Var) {
        e16Var.getClass();
        this.a = e16Var;
        this.b = new cea(e16Var.d());
    }

    @Override // e16
    public final void b(a40 a40Var, Object obj) {
        if (obj != null) {
            a40Var.j(this.a, obj);
        } else {
            a40Var.g();
        }
    }

    @Override // e16
    public final Object c(prf prfVar) {
        if (prfVar.i()) {
            return prfVar.l(this.a);
        }
        return null;
    }

    @Override // e16
    public final bea d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && zu7.class == obj.getClass() && qv5.a(this.a, ((zu7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
