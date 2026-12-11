// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class y06 extends gc1 {
    public final h16 r;

    public y06(dz2 dz2Var, h16 h16Var) {
        super(1, dz2Var);
        this.r = h16Var;
    }

    @Override // gc1
    public final Throwable p(h16 h16Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof a16) || (c = ((a16) v).c()) == null) ? v instanceof xr2 ? ((xr2) v).a : h16Var.getCancellationException() : c;
    }

    @Override // gc1
    public final String y() {
        return "AwaitContinuation";
    }
}
