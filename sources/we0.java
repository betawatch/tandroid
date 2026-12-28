// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class we0 implements hc1 {
    public final ve0[] a;

    public we0(ve0[] ve0VarArr) {
        this.a = ve0VarArr;
    }

    @Override // hc1
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (ve0 ve0Var : this.a) {
            ts3 ts3Var = ve0Var.f;
            if (ts3Var == null) {
                uy5.f("handle");
                throw null;
            }
            ts3Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
