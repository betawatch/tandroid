// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zq3 extends ky9 {
    public static final /* synthetic */ long f = jy.a.objectFieldOffset(zq3.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // ky9, lz5
    public final void f(Object obj) {
        g(obj);
    }

    @Override // ky9, lz5
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = jy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    pef.c(c1i.a(this.e), fph.a(obj));
                    return;
                } else {
                    une.b("Already resumed");
                    return;
                }
            }
            zq3 zq3Var = this;
            if (unsafe.compareAndSwapInt(zq3Var, j, 0, 2)) {
                return;
            } else {
                this = zq3Var;
            }
        }
    }
}
