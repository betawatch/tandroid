// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class wz5 extends bc1 {
    public final f06 r;

    public wz5(bz2 bz2Var, f06 f06Var) {
        super(1, bz2Var);
        this.r = f06Var;
    }

    @Override // bc1
    public final Throwable p(f06 f06Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof yz5) || (c = ((yz5) v).c()) == null) ? v instanceof tr2 ? ((tr2) v).a : f06Var.getCancellationException() : c;
    }

    @Override // bc1
    public final String y() {
        return "AwaitContinuation";
    }
}
