// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wu9 extends b86 {
    public final c86 e;

    public wu9(c86 c86Var) {
        this.e = c86Var;
    }

    @Override // b86
    public final boolean k() {
        return false;
    }

    @Override // b86
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof iu2;
        c86 c86Var = this.e;
        if (z) {
            c86Var.resumeWith(c4h.a(((iu2) v).a));
        } else {
            c86Var.resumeWith(blf.a(v));
        }
    }
}
