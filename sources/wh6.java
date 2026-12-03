// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class wh6 {
    public static final /* synthetic */ long a = qx.a.objectFieldOffset(wh6.class.getDeclaredField("_cur$volatile"));
    private volatile /* synthetic */ Object _cur$volatile = new yh6(8, false);

    public final boolean a(Runnable runnable) {
        wh6 wh6Var;
        while (true) {
            Unsafe unsafe = qx.a;
            long j = a;
            yh6 yh6Var = (yh6) unsafe.getObjectVolatile(this, j);
            int a2 = yh6Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 == 1) {
                yh6 c = yh6Var.c();
                while (true) {
                    Unsafe unsafe2 = qx.a;
                    wh6Var = this;
                    if (!unsafe2.compareAndSwapObject(wh6Var, a, yh6Var, c) && unsafe2.getObjectVolatile(wh6Var, j) == yh6Var) {
                        this = wh6Var;
                    }
                }
            } else {
                if (a2 == 2) {
                    return false;
                }
                wh6Var = this;
            }
            this = wh6Var;
        }
    }

    public final void b() {
        wh6 wh6Var;
        while (true) {
            Unsafe unsafe = qx.a;
            long j = a;
            yh6 yh6Var = (yh6) unsafe.getObjectVolatile(this, j);
            if (yh6Var.b()) {
                return;
            }
            yh6 c = yh6Var.c();
            while (true) {
                wh6Var = this;
                if (!qx.a.compareAndSwapObject(wh6Var, a, yh6Var, c) && qx.a.getObjectVolatile(wh6Var, j) == yh6Var) {
                    this = wh6Var;
                }
            }
            this = wh6Var;
        }
    }

    public final int c() {
        yh6 yh6Var = (yh6) qx.a.getObjectVolatile(this, a);
        yh6Var.getClass();
        long longVolatile = qx.a.getLongVolatile(yh6Var, yh6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        wh6 wh6Var;
        while (true) {
            Unsafe unsafe = qx.a;
            long j = a;
            yh6 yh6Var = (yh6) unsafe.getObjectVolatile(this, j);
            Object d = yh6Var.d();
            if (d != yh6.e) {
                return d;
            }
            yh6 c = yh6Var.c();
            while (true) {
                wh6Var = this;
                if (!qx.a.compareAndSwapObject(wh6Var, a, yh6Var, c) && qx.a.getObjectVolatile(wh6Var, j) == yh6Var) {
                    this = wh6Var;
                }
            }
            this = wh6Var;
        }
    }
}
