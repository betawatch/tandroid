// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class y74 extends a84 {
    public final jc1 c;
    public final /* synthetic */ c84 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y74(c84 c84Var, long j, jc1 jc1Var) {
        super(j);
        this.d = c84Var;
        this.c = jc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // a84
    public final String toString() {
        return super.toString() + this.c;
    }
}
