// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class xq6 {
    public static final /* synthetic */ long a = cz.a.objectFieldOffset(xq6.class.getDeclaredField("_cur$volatile"));
    private volatile /* synthetic */ Object _cur$volatile = new zq6(8, false);

    public final boolean a(Runnable runnable) {
        xq6 xq6Var;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = a;
            zq6 zq6Var = (zq6) unsafe.getObjectVolatile(this, j);
            int a2 = zq6Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 == 1) {
                zq6 c = zq6Var.c();
                while (true) {
                    Unsafe unsafe2 = cz.a;
                    xq6Var = this;
                    if (!unsafe2.compareAndSwapObject(xq6Var, a, zq6Var, c) && unsafe2.getObjectVolatile(xq6Var, j) == zq6Var) {
                        this = xq6Var;
                    }
                }
            } else {
                if (a2 == 2) {
                    return false;
                }
                xq6Var = this;
            }
            this = xq6Var;
        }
    }

    public final void b() {
        xq6 xq6Var;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = a;
            zq6 zq6Var = (zq6) unsafe.getObjectVolatile(this, j);
            if (zq6Var.b()) {
                return;
            }
            zq6 c = zq6Var.c();
            while (true) {
                xq6Var = this;
                if (!cz.a.compareAndSwapObject(xq6Var, a, zq6Var, c) && cz.a.getObjectVolatile(xq6Var, j) == zq6Var) {
                    this = xq6Var;
                }
            }
            this = xq6Var;
        }
    }

    public final int c() {
        zq6 zq6Var = (zq6) cz.a.getObjectVolatile(this, a);
        zq6Var.getClass();
        long longVolatile = cz.a.getLongVolatile(zq6Var, zq6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        xq6 xq6Var;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = a;
            zq6 zq6Var = (zq6) unsafe.getObjectVolatile(this, j);
            Object d = zq6Var.d();
            if (d != zq6.e) {
                return d;
            }
            zq6 c = zq6Var.c();
            while (true) {
                xq6Var = this;
                if (!cz.a.compareAndSwapObject(xq6Var, a, zq6Var, c) && cz.a.getObjectVolatile(xq6Var, j) == zq6Var) {
                    this = xq6Var;
                }
            }
            this = xq6Var;
        }
    }
}
