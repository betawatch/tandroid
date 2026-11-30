// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class xr2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = ex.a;
        a = unsafe.objectFieldOffset(xr2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(xr2.class.getDeclaredField("_prev$volatile"));
    }

    public xr2(z2a z2aVar) {
        this._prev$volatile = z2aVar;
    }

    public final void b() {
        ex.a.putObjectVolatile(this, b, (Object) null);
    }

    public final xr2 c() {
        Object objectVolatile = ex.a.getObjectVolatile(this, a);
        if (objectVolatile == fe3.a) {
            return null;
        }
        return (xr2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        xr2 xr2Var;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = ex.a;
            long j = b;
            xr2 xr2Var2 = (xr2) unsafe2.getObjectVolatile(this, j);
            while (xr2Var2 != null && xr2Var2.d()) {
                xr2Var2 = (xr2) ex.a.getObjectVolatile(xr2Var2, j);
            }
            xr2 c2 = c();
            c2.getClass();
            do {
                xr2Var = c2;
                if (!xr2Var.d()) {
                    break;
                } else {
                    c2 = xr2Var.c();
                }
            } while (c2 != null);
            while (true) {
                Object objectVolatile = ex.a.getObjectVolatile(xr2Var, j);
                xr2 xr2Var3 = ((xr2) objectVolatile) == null ? null : xr2Var2;
                do {
                    unsafe = ex.a;
                    if (unsafe.compareAndSwapObject(xr2Var, b, objectVolatile, xr2Var3)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(xr2Var, j) == objectVolatile);
            }
            if (xr2Var2 != null) {
                unsafe.putObjectVolatile(xr2Var2, a, xr2Var);
            }
            if (!xr2Var.d() || xr2Var.c() == null) {
                if (xr2Var2 == null || !xr2Var2.d()) {
                    return;
                }
            }
        }
    }
}
