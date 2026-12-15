// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class x1c implements x1a {
    public final x1a a;
    public final long b;

    public x1c(x1a x1aVar, long j) {
        this.a = x1aVar;
        this.b = j;
    }

    @Override // x1a
    public final int a() {
        return this.a.a();
    }

    @Override // x1a
    public final void b() {
        this.a.b();
    }

    @Override // x1a
    public final boolean j() {
        return this.a.j();
    }

    @Override // x1a
    public final int o(long j) {
        return this.a.o(j - this.b);
    }

    @Override // x1a
    public final int t(qq4 qq4Var, nc3 nc3Var, int i) {
        int t = this.a.t(qq4Var, nc3Var, i);
        if (t == -4) {
            nc3Var.e += this.b;
        }
        return t;
    }
}
