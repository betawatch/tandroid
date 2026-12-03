// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class yn7 implements tb1, ruc {
    public final vb1 a;
    public final /* synthetic */ zn7 b;

    public yn7(zn7 zn7Var, vb1 vb1Var) {
        this.b = zn7Var;
        this.a = vb1Var;
    }

    @Override // ruc
    public final void a(s4a s4aVar, int i) {
        this.a.a(s4aVar, i);
    }

    @Override // tb1
    public final iu5 b(Object obj, cv4 cv4Var) {
        zn7 zn7Var = this.b;
        ub1 ub1Var = new ub1(zn7Var, this);
        iu5 E = this.a.E((gfc) obj, ub1Var);
        if (E != null) {
            zn7.h.set(zn7Var, null);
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
