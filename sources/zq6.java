// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class zq6 {
    public static final /* synthetic */ long a = cz.a.objectFieldOffset(zq6.class.getDeclaredField("_cur$volatile"));
    private volatile /* synthetic */ Object _cur$volatile = new br6(8, false);

    public final boolean a(Runnable runnable) {
        zq6 zq6Var;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = a;
            br6 br6Var = (br6) unsafe.getObjectVolatile(this, j);
            int a2 = br6Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 == 1) {
                br6 c = br6Var.c();
                while (true) {
                    Unsafe unsafe2 = cz.a;
                    zq6Var = this;
                    if (!unsafe2.compareAndSwapObject(zq6Var, a, br6Var, c) && unsafe2.getObjectVolatile(zq6Var, j) == br6Var) {
                        this = zq6Var;
                    }
                }
            } else {
                if (a2 == 2) {
                    return false;
                }
                zq6Var = this;
            }
            this = zq6Var;
        }
    }

    public final void b() {
        zq6 zq6Var;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = a;
            br6 br6Var = (br6) unsafe.getObjectVolatile(this, j);
            if (br6Var.b()) {
                return;
            }
            br6 c = br6Var.c();
            while (true) {
                zq6Var = this;
                if (!cz.a.compareAndSwapObject(zq6Var, a, br6Var, c) && cz.a.getObjectVolatile(zq6Var, j) == br6Var) {
                    this = zq6Var;
                }
            }
            this = zq6Var;
        }
    }

    public final int c() {
        br6 br6Var = (br6) cz.a.getObjectVolatile(this, a);
        br6Var.getClass();
        long longVolatile = cz.a.getLongVolatile(br6Var, br6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        zq6 zq6Var;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = a;
            br6 br6Var = (br6) unsafe.getObjectVolatile(this, j);
            Object d = br6Var.d();
            if (d != br6.e) {
                return d;
            }
            br6 c = br6Var.c();
            while (true) {
                zq6Var = this;
                if (!cz.a.compareAndSwapObject(zq6Var, a, br6Var, c) && cz.a.getObjectVolatile(zq6Var, j) == br6Var) {
                    this = zq6Var;
                }
            }
            this = zq6Var;
        }
    }
}
