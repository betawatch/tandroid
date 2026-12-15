// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class zdd extends st2 {
    public final bi0 k;

    public zdd(bi0 bi0Var) {
        this.k = bi0Var;
    }

    public void A(a2c a2cVar) {
        n(new uo6(a2cVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override // bi0
    public boolean a(hz6 hz6Var) {
        return this.k.a(hz6Var);
    }

    @Override // bi0
    public a2c h() {
        return this.k.h();
    }

    @Override // bi0
    public final hz6 i() {
        return this.k.i();
    }

    @Override // bi0
    public boolean j() {
        return this.k.j();
    }

    @Override // bi0
    public final void m(ucc uccVar) {
        this.j = gmc.q(null);
        B();
    }

    @Override // bi0
    public void t(hz6 hz6Var) {
        this.k.t(hz6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // st2
    public final w57 u(Integer num, w57 w57Var) {
        return z(w57Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // st2
    public final long v(long j, Integer num) {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // st2
    public final int w(int i, Integer num) {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // st2
    public final void x(Integer num, bi0 bi0Var, a2c a2cVar) {
        A(a2cVar);
    }

    public w57 z(w57 w57Var) {
        return w57Var;
    }
}
