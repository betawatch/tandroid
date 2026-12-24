// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vv3 extends nca {
    public static final /* synthetic */ long f = ez.a.objectFieldOffset(vv3.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // nca, v86
    public final void f(Object obj) {
        g(obj);
    }

    @Override // nca, v86
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = ez.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    we8.b(jef.a(this.e), v1f.a(obj));
                    return;
                } else {
                    w5c.h("Already resumed");
                    return;
                }
            }
            vv3 vv3Var = this;
            if (unsafe.compareAndSwapInt(vv3Var, j, 0, 2)) {
                return;
            } else {
                this = vv3Var;
            }
        }
    }
}
