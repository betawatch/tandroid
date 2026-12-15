// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class w74 extends y74 {
    public final jc1 c;
    public final /* synthetic */ a84 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w74(a84 a84Var, long j, jc1 jc1Var) {
        super(j);
        this.d = a84Var;
        this.c = jc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // y74
    public final String toString() {
        return super.toString() + this.c;
    }
}
