// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class we0 implements ic1 {
    public final ve0[] a;

    public we0(ve0[] ve0VarArr) {
        this.a = ve0VarArr;
    }

    @Override // ic1
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (ve0 ve0Var : this.a) {
            us3 us3Var = ve0Var.f;
            if (us3Var == null) {
                vy5.f("handle");
                throw null;
            }
            us3Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
