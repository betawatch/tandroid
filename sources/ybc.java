// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ybc extends l86 {
    public static final /* synthetic */ long h = ez.a.objectFieldOffset(ybc.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ int _state$volatile;
    public final Thread e = Thread.currentThread();
    public aw3 f;

    public static void n(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override // l86
    public final boolean k() {
        return true;
    }

    @Override // l86
    public final void l(Throwable th) {
        while (true) {
            Unsafe unsafe = ez.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1 || intVolatile == 2 || intVolatile == 3) {
                    return;
                }
                n(intVolatile);
                throw null;
            }
            ybc ybcVar = this;
            if (unsafe.compareAndSwapInt(ybcVar, h, intVolatile, 2)) {
                ybcVar.e.interrupt();
                unsafe.putIntVolatile(ybcVar, j, 3);
                return;
            }
            this = ybcVar;
        }
    }

    public final void m() {
        ybc ybcVar;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == 0) {
                ybcVar = this;
                if (unsafe.compareAndSwapInt(ybcVar, j, intVolatile, 1)) {
                    aw3 aw3Var = ybcVar.f;
                    if (aw3Var != null) {
                        aw3Var.dispose();
                        return;
                    }
                    return;
                }
            } else {
                if (intVolatile != 2) {
                    if (intVolatile == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        n(intVolatile);
                        throw null;
                    }
                }
                ybcVar = this;
            }
            this = ybcVar;
        }
    }
}
