// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class z1c implements y1a {
    public final y1a a;
    public final long b;

    public z1c(y1a y1aVar, long j) {
        this.a = y1aVar;
        this.b = j;
    }

    @Override // y1a
    public final int a() {
        return this.a.a();
    }

    @Override // y1a
    public final void b() {
        this.a.b();
    }

    @Override // y1a
    public final boolean j() {
        return this.a.j();
    }

    @Override // y1a
    public final int o(long j) {
        return this.a.o(j - this.b);
    }

    @Override // y1a
    public final int t(rq4 rq4Var, nc3 nc3Var, int i) {
        int t = this.a.t(rq4Var, nc3Var, i);
        if (t == -4) {
            nc3Var.e += this.b;
        }
        return t;
    }
}
