// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class w16 extends jc1 {
    public final f26 r;

    public w16(qz2 qz2Var, f26 f26Var) {
        super(1, qz2Var);
        this.r = f26Var;
    }

    @Override // jc1
    public final Throwable p(f26 f26Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof y16) || (c = ((y16) v).c()) == null) ? v instanceof js2 ? ((js2) v).a : f26Var.getCancellationException() : c;
    }

    @Override // jc1
    public final String y() {
        return "AwaitContinuation";
    }
}
