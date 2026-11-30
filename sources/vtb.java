// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vtb extends jw5 {
    public static final /* synthetic */ long h = ex.a.objectFieldOffset(vtb.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ int _state$volatile;
    public final Thread e = Thread.currentThread();
    public op3 f;

    public static void n(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override // jw5
    public final boolean k() {
        return true;
    }

    @Override // jw5
    public final void l(Throwable th) {
        while (true) {
            Unsafe unsafe = ex.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1 || intVolatile == 2 || intVolatile == 3) {
                    return;
                }
                n(intVolatile);
                throw null;
            }
            vtb vtbVar = this;
            if (unsafe.compareAndSwapInt(vtbVar, h, intVolatile, 2)) {
                vtbVar.e.interrupt();
                unsafe.putIntVolatile(vtbVar, j, 3);
                return;
            }
            this = vtbVar;
        }
    }

    public final void m() {
        vtb vtbVar;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == 0) {
                vtbVar = this;
                if (unsafe.compareAndSwapInt(vtbVar, j, intVolatile, 1)) {
                    op3 op3Var = vtbVar.f;
                    if (op3Var != null) {
                        op3Var.dispose();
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
                vtbVar = this;
            }
            this = vtbVar;
        }
    }
}
