// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class z16 extends jc1 {
    public final i26 r;

    public z16(qz2 qz2Var, i26 i26Var) {
        super(1, qz2Var);
        this.r = i26Var;
    }

    @Override // jc1
    public final Throwable p(i26 i26Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof b26) || (c = ((b26) v).c()) == null) ? v instanceof js2 ? ((js2) v).a : i26Var.getCancellationException() : c;
    }

    @Override // jc1
    public final String y() {
        return "AwaitContinuation";
    }
}
