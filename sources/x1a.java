// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class x1a extends c2 implements a03 {
    public final dz2 e;

    public x1a(dz2 dz2Var, qz2 qz2Var) {
        super(qz2Var, true);
        this.e = dz2Var;
    }

    @Override // h16
    public final boolean A() {
        return true;
    }

    @Override // h16
    public void f(Object obj) {
        vfc.c(zye.a(this.e), s7e.a(obj));
    }

    @Override // h16
    public void g(Object obj) {
        this.e.resumeWith(s7e.a(obj));
    }

    @Override // a03
    public final a03 getCallerFrame() {
        dz2 dz2Var = this.e;
        if (dz2Var instanceof a03) {
            return (a03) dz2Var;
        }
        return null;
    }
}
