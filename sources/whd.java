// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class whd extends qt2 {
    public final bi0 k;

    public whd(bi0 bi0Var) {
        this.k = bi0Var;
    }

    public void A(y4c y4cVar) {
        n(new np6(y4cVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override // bi0
    public boolean a(p07 p07Var) {
        return this.k.a(p07Var);
    }

    @Override // bi0
    public y4c h() {
        return this.k.h();
    }

    @Override // bi0
    public final p07 i() {
        return this.k.i();
    }

    @Override // bi0
    public boolean j() {
        return this.k.j();
    }

    @Override // bi0
    public final void m(ufc ufcVar) {
        this.j = spc.q(null);
        B();
    }

    @Override // bi0
    public void t(p07 p07Var) {
        this.k.t(p07Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qt2
    public final f77 u(Integer num, f77 f77Var) {
        return z(f77Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qt2
    public final long v(long j, Integer num) {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qt2
    public final int w(int i, Integer num) {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qt2
    public final void x(Integer num, bi0 bi0Var, y4c y4cVar) {
        A(y4cVar);
    }

    public f77 z(f77 f77Var) {
        return f77Var;
    }
}
