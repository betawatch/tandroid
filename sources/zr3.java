// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zr3 extends h3a {
    public static final /* synthetic */ long f = cy.a.objectFieldOffset(zr3.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // h3a, g26
    public final void f(Object obj) {
        g(obj);
    }

    @Override // h3a, g26
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = cy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    xhc.c(f1f.a(this.e), dae.a(obj));
                    return;
                } else {
                    trb.b("Already resumed");
                    return;
                }
            }
            zr3 zr3Var = this;
            if (unsafe.compareAndSwapInt(zr3Var, j, 0, 2)) {
                return;
            } else {
                this = zr3Var;
            }
        }
    }
}
