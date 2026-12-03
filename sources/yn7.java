// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class yn7 implements ub1, ruc {
    public final wb1 a;
    public final /* synthetic */ zn7 b;

    public yn7(zn7 zn7Var, wb1 wb1Var) {
        this.b = zn7Var;
        this.a = wb1Var;
    }

    @Override // ruc
    public final void a(s4a s4aVar, int i) {
        this.a.a(s4aVar, i);
    }

    @Override // ub1
    public final ju5 b(Object obj, dv4 dv4Var) {
        zn7 zn7Var = this.b;
        vb1 vb1Var = new vb1(zn7Var, this);
        ju5 E = this.a.E((gfc) obj, vb1Var);
        if (E != null) {
            zn7.h.set(zn7Var, null);
        }
        return E;
    }

    @Override // ub1
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override // xy2
    public final kz2 getContext() {
        return this.a.e;
    }

    @Override // xy2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
