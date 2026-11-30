// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xg9 extends jw5 {
    public final kw5 e;

    public xg9(kw5 kw5Var) {
        this.e = kw5Var;
    }

    @Override // jw5
    public final boolean k() {
        return false;
    }

    @Override // jw5
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof hq2;
        kw5 kw5Var = this.e;
        if (z) {
            kw5Var.resumeWith(k0f.a(((hq2) v).a));
        } else {
            kw5Var.resumeWith(vhd.a(v));
        }
    }
}
