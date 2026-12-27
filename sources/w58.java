// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class w58 implements aa6 {
    public final aa6 a;
    public final yqa b;

    public w58(aa6 aa6Var) {
        aa6Var.getClass();
        this.a = aa6Var;
        this.b = new yqa(aa6Var.d());
    }

    @Override // aa6
    public final void b(s50 s50Var, Object obj) {
        if (obj != null) {
            s50Var.j(this.a, obj);
        } else {
            s50Var.g();
        }
    }

    @Override // aa6
    public final Object c(bsh bshVar) {
        if (bshVar.i()) {
            return bshVar.l(this.a);
        }
        return null;
    }

    @Override // aa6
    public final xqa d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && w58.class == obj.getClass() && i46.a(this.a, ((w58) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
