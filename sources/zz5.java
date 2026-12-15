// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zz5 extends w16 {
    public static final /* synthetic */ long f = cy.a.objectFieldOffset(zz5.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final tv4 e;

    public zz5(tv4 tv4Var) {
        this.e = tv4Var;
    }

    @Override // w16
    public final boolean k() {
        return true;
    }

    @Override // w16
    public final void l(Throwable th) {
        if (cy.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
