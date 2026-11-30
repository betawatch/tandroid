// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class y7d extends mr2 {
    public final rg0 k;

    public y7d(rg0 rg0Var) {
        this.k = rg0Var;
    }

    public void A(xvb xvbVar) {
        n(new lk6(xvbVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override // rg0
    public boolean a(lv6 lv6Var) {
        return this.k.a(lv6Var);
    }

    @Override // rg0
    public xvb h() {
        return this.k.h();
    }

    @Override // rg0
    public final lv6 i() {
        return this.k.i();
    }

    @Override // rg0
    public boolean j() {
        return this.k.j();
    }

    @Override // rg0
    public final void m(t6c t6cVar) {
        this.j = egc.q(null);
        B();
    }

    @Override // rg0
    public void t(lv6 lv6Var) {
        this.k.t(lv6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mr2
    public final a27 u(Integer num, a27 a27Var) {
        return z(a27Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mr2
    public final long v(long j, Integer num) {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mr2
    public final int w(int i, Integer num) {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mr2
    public final void x(Integer num, rg0 rg0Var, xvb xvbVar) {
        A(xvbVar);
    }

    public a27 z(a27 a27Var) {
        return a27Var;
    }
}
