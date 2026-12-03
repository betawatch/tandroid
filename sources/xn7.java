// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class xn7 implements tb1, quc {
    public final vb1 a;
    public final /* synthetic */ yn7 b;

    public xn7(yn7 yn7Var, vb1 vb1Var) {
        this.b = yn7Var;
        this.a = vb1Var;
    }

    @Override // quc
    public final void a(r4a r4aVar, int i) {
        this.a.a(r4aVar, i);
    }

    @Override // tb1
    public final hu5 b(Object obj, bv4 bv4Var) {
        yn7 yn7Var = this.b;
        ub1 ub1Var = new ub1(yn7Var, this);
        hu5 E = this.a.E((ffc) obj, ub1Var);
        if (E != null) {
            yn7.h.set(yn7Var, null);
        }
        return E;
    }

    @Override // tb1
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override // wy2
    public final jz2 getContext() {
        return this.a.e;
    }

    @Override // wy2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
