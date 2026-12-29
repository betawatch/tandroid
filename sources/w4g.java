// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class w4g extends et2 {
    public final ri0 k;

    public w4g(ri0 ri0Var) {
        this.k = ri0Var;
    }

    public void A(dqe dqeVar) {
        n(new vp6(dqeVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override // ri0
    public boolean a(u07 u07Var) {
        return this.k.a(u07Var);
    }

    @Override // ri0
    public dqe h() {
        return this.k.h();
    }

    @Override // ri0
    public final u07 i() {
        return this.k.i();
    }

    @Override // ri0
    public boolean j() {
        return this.k.j();
    }

    @Override // ri0
    public final void m(b1f b1fVar) {
        this.j = lbf.r(null);
        B();
    }

    @Override // ri0
    public void t(u07 u07Var) {
        this.k.t(u07Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // et2
    public final h77 u(Integer num, h77 h77Var) {
        return z(h77Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // et2
    public final long v(long j, Integer num) {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // et2
    public final int w(int i, Integer num) {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // et2
    public final void x(Integer num, ri0 ri0Var, dqe dqeVar) {
        A(dqeVar);
    }

    public h77 z(h77 h77Var) {
        return h77Var;
    }
}
