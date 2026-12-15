// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class yz5 extends v16 {
    public static final /* synthetic */ long f = cy.a.objectFieldOffset(yz5.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final sv4 e;

    public yz5(sv4 sv4Var) {
        this.e = sv4Var;
    }

    @Override // v16
    public final boolean k() {
        return true;
    }

    @Override // v16
    public final void l(Throwable th) {
        if (cy.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
