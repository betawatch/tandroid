// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zr3 extends j3a {
    public static final /* synthetic */ long f = cy.a.objectFieldOffset(zr3.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // j3a, i26
    public final void f(Object obj) {
        g(obj);
    }

    @Override // j3a, i26
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = cy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    zhc.c(h1f.a(this.e), fae.a(obj));
                    return;
                } else {
                    vrb.b("Already resumed");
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
