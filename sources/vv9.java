// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vv9 extends d86 {
    public final e86 e;

    public vv9(e86 e86Var) {
        this.e = e86Var;
    }

    @Override // d86
    public final boolean k() {
        return false;
    }

    @Override // d86
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof ju2;
        e86 e86Var = this.e;
        if (z) {
            e86Var.resumeWith(q5h.a(((ju2) v).a));
        } else {
            e86Var.resumeWith(mmf.a(v));
        }
    }
}
