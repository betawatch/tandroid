// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class xj9 extends ez5 {
    public final fz5 e;

    public xj9(fz5 fz5Var) {
        this.e = fz5Var;
    }

    @Override // ez5
    public final boolean k() {
        return false;
    }

    @Override // ez5
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof or2;
        fz5 fz5Var = this.e;
        if (z) {
            fz5Var.resumeWith(j4f.a(((or2) v).a));
        } else {
            fz5Var.resumeWith(vld.a(v));
        }
    }
}
