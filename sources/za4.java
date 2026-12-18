// default package

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class za4 extends ua4 implements fj3 {
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ int s = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = ey.a;
        r = unsafe.objectFieldOffset(za4.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(za4.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(za4.class.getDeclaredField("_isCompleted$volatile"));
    }

    public tu3 a(long j, ibc ibcVar, i13 i13Var) {
        return rf3.a.a(j, ibcVar, i13Var);
    }

    @Override // fj3
    public final void b(long j, ad1 ad1Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            va4 va4Var = new va4(this, j2 + nanoTime, ad1Var);
            s(nanoTime, va4Var);
            ad1Var.v(new vc1(va4Var, (byte) 2));
        }
    }

    @Override // l13
    public final void c(i13 i13Var, Runnable runnable) {
        m(runnable);
    }

    @Override // ua4
    public final long k() {
        Unsafe unsafe;
        za4 za4Var;
        Unsafe unsafe2;
        Runnable runnable;
        xa4 xa4Var;
        cv3 cv3Var = czd.b;
        long j = r;
        if (!l()) {
            n();
            loop0: while (true) {
                unsafe = ey.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile != null) {
                    if (!(objectVolatile instanceof zp6)) {
                        za4Var = this;
                        if (objectVolatile == cv3Var) {
                            break;
                        }
                        do {
                            unsafe2 = ey.a;
                            if (unsafe2.compareAndSwapObject(za4Var, r, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(za4Var, j) == objectVolatile);
                        this = za4Var;
                    } else {
                        zp6 zp6Var = (zp6) objectVolatile;
                        Object d = zp6Var.d();
                        if (d != zp6.e) {
                            Runnable runnable2 = (Runnable) d;
                            za4Var = this;
                            runnable = runnable2;
                            unsafe2 = unsafe;
                            break;
                        }
                        zp6 c = zp6Var.c();
                        while (true) {
                            Unsafe unsafe3 = ey.a;
                            za4Var = this;
                            if (!unsafe3.compareAndSwapObject(za4Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(za4Var, j) == objectVolatile) {
                                this = za4Var;
                            }
                        }
                        this = za4Var;
                    }
                } else {
                    za4Var = this;
                    break;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            lt ltVar = za4Var.e;
            if (((ltVar == null || ltVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(za4Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof zp6) {
                        long longVolatile = unsafe2.getLongVolatile((zp6) objectVolatile2, zp6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == cv3Var) {
                        return Long.MAX_VALUE;
                    }
                }
                ya4 ya4Var = (ya4) unsafe.getObjectVolatile(za4Var, h);
                if (ya4Var != null) {
                    synchronized (ya4Var) {
                        xa4[] xa4VarArr = ya4Var.a;
                        xa4Var = xa4VarArr != null ? xa4VarArr[0] : null;
                    }
                    if (xa4Var != null) {
                        long nanoTime = xa4Var.a - System.nanoTime();
                        if (nanoTime >= 0) {
                            return nanoTime;
                        }
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    public void m(Runnable runnable) {
        n();
        if (!o(runnable)) {
            qf3.w.m(runnable);
            return;
        }
        Thread p = p();
        if (Thread.currentThread() != p) {
            LockSupport.unpark(p);
        }
    }

    public final void n() {
        xa4 xa4Var;
        ya4 ya4Var = (ya4) ey.a.getObjectVolatile(this, h);
        if (ya4Var == null || ya4Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (ya4Var) {
                xa4[] xa4VarArr = ya4Var.a;
                xa4 xa4Var2 = xa4VarArr != null ? xa4VarArr[0] : null;
                if (xa4Var2 != null) {
                    xa4Var = ((nanoTime - xa4Var2.a) > 0L ? 1 : ((nanoTime - xa4Var2.a) == 0L ? 0 : -1)) >= 0 ? o(xa4Var2) : false ? ya4Var.d(0) : null;
                }
            }
        } while (xa4Var != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0075, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean o(Runnable runnable) {
        za4 za4Var;
        Runnable runnable2;
        Unsafe unsafe;
        Unsafe unsafe2;
        loop0: while (true) {
            Unsafe unsafe3 = ey.a;
            long j = r;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (unsafe3.getIntVolatile(this, n) != 0) {
                return false;
            }
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe4 = ey.a;
                    za4 za4Var2 = this;
                    runnable2 = runnable;
                    za4Var = za4Var2;
                    if (unsafe4.compareAndSwapObject(za4Var2, r, (Object) null, runnable2)) {
                        break loop0;
                    }
                    if (unsafe4.getObjectVolatile(za4Var, j) == null) {
                        this = za4Var;
                        runnable = runnable2;
                    }
                }
                this = za4Var;
                runnable = runnable2;
            } else {
                za4Var = this;
                runnable2 = runnable;
                if (objectVolatile instanceof zp6) {
                    zp6 zp6Var = (zp6) objectVolatile;
                    int a = zp6Var.a(runnable2);
                    if (a == 0) {
                        break;
                    }
                    if (a == 1) {
                        zp6 c = zp6Var.c();
                        do {
                            unsafe2 = ey.a;
                            if (!unsafe2.compareAndSwapObject(za4Var, r, objectVolatile, c)) {
                            }
                        } while (unsafe2.getObjectVolatile(za4Var, j) == objectVolatile);
                    } else if (a == 2) {
                        break;
                    }
                    this = za4Var;
                    runnable = runnable2;
                } else {
                    if (objectVolatile == czd.b) {
                        break;
                    }
                    zp6 zp6Var2 = new zp6(8, true);
                    zp6Var2.a((Runnable) objectVolatile);
                    zp6Var2.a(runnable2);
                    do {
                        unsafe = ey.a;
                        if (unsafe.compareAndSwapObject(za4Var, r, objectVolatile, zp6Var2)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(za4Var, j) == objectVolatile);
                    this = za4Var;
                    runnable = runnable2;
                }
            }
        }
        return false;
    }

    public abstract Thread p();

    public final boolean q() {
        lt ltVar = this.e;
        if (ltVar != null ? ltVar.isEmpty() : true) {
            Unsafe unsafe = ey.a;
            ya4 ya4Var = (ya4) unsafe.getObjectVolatile(this, h);
            if (ya4Var != null && ya4Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof zp6) {
                    long longVolatile = unsafe.getLongVolatile((zp6) objectVolatile, zp6.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == czd.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void r(long j, xa4 xa4Var) {
        qf3.w.s(j, xa4Var);
    }

    public final void s(long j, xa4 xa4Var) {
        za4 za4Var;
        int c;
        Unsafe unsafe;
        Thread p;
        long j2 = h;
        Unsafe unsafe2 = ey.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            za4Var = this;
            c = 1;
        } else {
            ya4 ya4Var = (ya4) unsafe2.getObjectVolatile(this, j2);
            if (ya4Var == null) {
                ya4 ya4Var2 = new ya4();
                ya4Var2.c = j;
                while (true) {
                    unsafe = ey.a;
                    za4Var = this;
                    if (unsafe.compareAndSwapObject(za4Var, h, (Object) null, ya4Var2) || unsafe.getObjectVolatile(za4Var, j2) != null) {
                        break;
                    } else {
                        this = za4Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(za4Var, j2);
                objectVolatile.getClass();
                ya4Var = (ya4) objectVolatile;
                unsafe2 = unsafe;
            } else {
                za4Var = this;
            }
            c = xa4Var.c(j, ya4Var, za4Var);
        }
        if (c != 0) {
            if (c == 1) {
                za4Var.r(j, xa4Var);
                return;
            } else {
                if (c != 2) {
                    wzb.b("unexpected result");
                    return;
                }
                return;
            }
        }
        ya4 ya4Var3 = (ya4) unsafe2.getObjectVolatile(za4Var, j2);
        if (ya4Var3 != null) {
            synchronized (ya4Var3) {
                xa4[] xa4VarArr = ya4Var3.a;
                r12 = xa4VarArr != null ? xa4VarArr[0] : null;
            }
        }
        if (r12 != xa4Var || Thread.currentThread() == (p = za4Var.p())) {
            return;
        }
        LockSupport.unpark(p);
    }

    @Override // ua4
    public void shutdown() {
        cv3 cv3Var;
        Unsafe unsafe;
        xa4 d;
        t9c.a.set(null);
        ey.a.putIntVolatile(this, n, 1);
        cv3 cv3Var2 = czd.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = ey.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                cv3Var = cv3Var2;
                if (!(objectVolatile instanceof zp6)) {
                    if (objectVolatile == cv3Var) {
                        break;
                    }
                    zp6 zp6Var = new zp6(8, true);
                    zp6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = ey.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, zp6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    cv3Var2 = cv3Var;
                } else {
                    ((zp6) objectVolatile).b();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = ey.a;
                    cv3Var = cv3Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, cv3Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        cv3Var2 = cv3Var;
                    }
                }
                cv3Var2 = cv3Var;
            }
        }
        while (k() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            ya4 ya4Var = (ya4) ey.a.getObjectVolatile(this, h);
            if (ya4Var == null) {
                return;
            }
            synchronized (ya4Var) {
                d = ya4Var.b() > 0 ? ya4Var.d(0) : null;
            }
            if (d == null) {
                return;
            } else {
                r(nanoTime, d);
            }
        }
    }
}
