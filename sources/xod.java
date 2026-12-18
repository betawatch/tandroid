// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class xod extends xu2 {
    public final ni0 k;

    public xod(ni0 ni0Var) {
        this.k = ni0Var;
    }

    public void A(uac uacVar) {
        n(new fu6(uacVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override // ni0
    public boolean a(g57 g57Var) {
        return this.k.a(g57Var);
    }

    @Override // ni0
    public uac h() {
        return this.k.h();
    }

    @Override // ni0
    public final g57 i() {
        return this.k.i();
    }

    @Override // ni0
    public boolean j() {
        return this.k.j();
    }

    @Override // ni0
    public final void m(olc olcVar) {
        this.j = ovc.r(null);
        B();
    }

    @Override // ni0
    public void t(g57 g57Var) {
        this.k.t(g57Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xu2
    public final sb7 u(Integer num, sb7 sb7Var) {
        return z(sb7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xu2
    public final long v(long j, Integer num) {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xu2
    public final int w(int i, Integer num) {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xu2
    public final void x(Integer num, ni0 ni0Var, uac uacVar) {
        A(uacVar);
    }

    public sb7 z(sb7 sb7Var) {
        return sb7Var;
    }
}
