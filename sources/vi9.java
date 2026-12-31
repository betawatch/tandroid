// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vi9 extends bz5 {
    public final cz5 e;

    public vi9(cz5 cz5Var) {
        this.e = cz5Var;
    }

    @Override // bz5
    public final boolean k() {
        return false;
    }

    @Override // bz5
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof fq2;
        cz5 cz5Var = this.e;
        if (z) {
            cz5Var.resumeWith(x7i.a(((fq2) v).a));
        } else {
            cz5Var.resumeWith(hog.a(v));
        }
    }
}
