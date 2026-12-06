// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class vbd extends ct2 {
    public final uh0 k;

    public vbd(uh0 uh0Var) {
        this.k = uh0Var;
    }

    public void A(uzb uzbVar) {
        n(new tm6(uzbVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override // uh0
    public boolean a(tx6 tx6Var) {
        return this.k.a(tx6Var);
    }

    @Override // uh0
    public uzb h() {
        return this.k.h();
    }

    @Override // uh0
    public final tx6 i() {
        return this.k.i();
    }

    @Override // uh0
    public boolean j() {
        return this.k.j();
    }

    @Override // uh0
    public final void m(nac nacVar) {
        this.j = dkc.q(null);
        B();
    }

    @Override // uh0
    public void t(tx6 tx6Var) {
        this.k.t(tx6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ct2
    public final j47 u(Integer num, j47 j47Var) {
        return z(j47Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ct2
    public final long v(long j, Integer num) {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ct2
    public final int w(int i, Integer num) {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ct2
    public final void x(Integer num, uh0 uh0Var, uzb uzbVar) {
        A(uzbVar);
    }

    public j47 z(j47 j47Var) {
        return j47Var;
    }
}
