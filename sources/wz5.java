// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class wz5 extends t16 {
    public static final /* synthetic */ long f = cy.a.objectFieldOffset(wz5.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final qv4 e;

    public wz5(qv4 qv4Var) {
        this.e = qv4Var;
    }

    @Override // t16
    public final boolean k() {
        return true;
    }

    @Override // t16
    public final void l(Throwable th) {
        if (cy.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
