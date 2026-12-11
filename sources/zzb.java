// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zzb implements o0a {
    public final o0a a;
    public final long b;

    public zzb(o0a o0aVar, long j) {
        this.a = o0aVar;
        this.b = j;
    }

    @Override // o0a
    public final int a() {
        return this.a.a();
    }

    @Override // o0a
    public final void f() {
        this.a.f();
    }

    @Override // o0a
    public final boolean j() {
        return this.a.j();
    }

    @Override // o0a
    public final int n(long j) {
        return this.a.n(j - this.b);
    }

    @Override // o0a
    public final int r(bq4 bq4Var, zb3 zb3Var, int i) {
        int r = this.a.r(bq4Var, zb3Var, i);
        if (r == -4) {
            zb3Var.e += this.b;
        }
        return r;
    }
}
