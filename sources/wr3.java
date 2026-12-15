// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class wr3 extends d3a {
    public static final /* synthetic */ long f = cy.a.objectFieldOffset(wr3.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // d3a, d26
    public final void f(Object obj) {
        g(obj);
    }

    @Override // d3a, d26
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = cy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    ohc.c(t0f.a(this.e), r9e.a(obj));
                    return;
                } else {
                    irb.b("Already resumed");
                    return;
                }
            }
            wr3 wr3Var = this;
            if (unsafe.compareAndSwapInt(wr3Var, j, 0, 2)) {
                return;
            } else {
                this = wr3Var;
            }
        }
    }
}
