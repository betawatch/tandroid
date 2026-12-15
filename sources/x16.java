// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class x16 extends jc1 {
    public final g26 r;

    public x16(qz2 qz2Var, g26 g26Var) {
        super(1, qz2Var);
        this.r = g26Var;
    }

    @Override // jc1
    public final Throwable p(g26 g26Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof z16) || (c = ((z16) v).c()) == null) ? v instanceof js2 ? ((js2) v).a : g26Var.getCancellationException() : c;
    }

    @Override // jc1
    public final String y() {
        return "AwaitContinuation";
    }
}
