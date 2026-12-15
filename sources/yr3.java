// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class yr3 extends g3a {
    public static final /* synthetic */ long f = cy.a.objectFieldOffset(yr3.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // g3a, f26
    public final void f(Object obj) {
        g(obj);
    }

    @Override // g3a, f26
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = cy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    vhc.c(d1f.a(this.e), bae.a(obj));
                    return;
                } else {
                    prb.b("Already resumed");
                    return;
                }
            }
            yr3 yr3Var = this;
            if (unsafe.compareAndSwapInt(yr3Var, j, 0, 2)) {
                return;
            } else {
                this = yr3Var;
            }
        }
    }
}
