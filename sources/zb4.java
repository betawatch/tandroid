// default package

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class zb4 extends ub4 implements bk3 {
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ int s = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = cz.a;
        r = unsafe.objectFieldOffset(zb4.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(zb4.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(zb4.class.getDeclaredField("_isCompleted$volatile"));
    }

    public uv3 a(long j, rwd rwdVar, c23 c23Var) {
        return ng3.a.a(j, rwdVar, c23Var);
    }

    @Override // bk3
    public final void b(long j, td1 td1Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            vb4 vb4Var = new vb4(this, j2 + nanoTime, td1Var);
            t(nanoTime, vb4Var);
            td1Var.v(new od1(vb4Var, (byte) 2));
        }
    }

    @Override // f23
    public final void d(c23 c23Var, Runnable runnable) {
        n(runnable);
    }

    @Override // ub4
    public final long l() {
        Unsafe unsafe;
        zb4 zb4Var;
        Unsafe unsafe2;
        Runnable runnable;
        xb4 xb4Var;
        dy2 dy2Var = alf.b;
        long j = r;
        if (!m()) {
            o();
            loop0: while (true) {
                unsafe = cz.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile != null) {
                    if (!(objectVolatile instanceof br6)) {
                        zb4Var = this;
                        if (objectVolatile == dy2Var) {
                            break;
                        }
                        do {
                            unsafe2 = cz.a;
                            if (unsafe2.compareAndSwapObject(zb4Var, r, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(zb4Var, j) == objectVolatile);
                        this = zb4Var;
                    } else {
                        br6 br6Var = (br6) objectVolatile;
                        Object d = br6Var.d();
                        if (d != br6.e) {
                            Runnable runnable2 = (Runnable) d;
                            zb4Var = this;
                            runnable = runnable2;
                            unsafe2 = unsafe;
                            break;
                        }
                        br6 c = br6Var.c();
                        while (true) {
                            Unsafe unsafe3 = cz.a;
                            zb4Var = this;
                            if (!unsafe3.compareAndSwapObject(zb4Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(zb4Var, j) == objectVolatile) {
                                this = zb4Var;
                            }
                        }
                        this = zb4Var;
                    }
                } else {
                    zb4Var = this;
                    break;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            ju juVar = zb4Var.e;
            if (((juVar == null || juVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(zb4Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof br6) {
                        long longVolatile = unsafe2.getLongVolatile((br6) objectVolatile2, br6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == dy2Var) {
                        return Long.MAX_VALUE;
                    }
                }
                yb4 yb4Var = (yb4) unsafe.getObjectVolatile(zb4Var, h);
                if (yb4Var != null) {
                    synchronized (yb4Var) {
                        xb4[] xb4VarArr = yb4Var.a;
                        xb4Var = xb4VarArr != null ? xb4VarArr[0] : null;
                    }
                    if (xb4Var != null) {
                        long nanoTime = xb4Var.a - System.nanoTime();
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

    public void n(Runnable runnable) {
        o();
        if (!p(runnable)) {
            mg3.w.n(runnable);
            return;
        }
        Thread q = q();
        if (Thread.currentThread() != q) {
            LockSupport.unpark(q);
        }
    }

    public final void o() {
        xb4 xb4Var;
        yb4 yb4Var = (yb4) cz.a.getObjectVolatile(this, h);
        if (yb4Var == null || yb4Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (yb4Var) {
                xb4[] xb4VarArr = yb4Var.a;
                xb4 xb4Var2 = xb4VarArr != null ? xb4VarArr[0] : null;
                if (xb4Var2 != null) {
                    xb4Var = ((nanoTime - xb4Var2.a) > 0L ? 1 : ((nanoTime - xb4Var2.a) == 0L ? 0 : -1)) >= 0 ? p(xb4Var2) : false ? yb4Var.d(0) : null;
                }
            }
        } while (xb4Var != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0075, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p(Runnable runnable) {
        zb4 zb4Var;
        Runnable runnable2;
        Unsafe unsafe;
        Unsafe unsafe2;
        loop0: while (true) {
            Unsafe unsafe3 = cz.a;
            long j = r;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (unsafe3.getIntVolatile(this, n) != 0) {
                return false;
            }
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe4 = cz.a;
                    zb4 zb4Var2 = this;
                    runnable2 = runnable;
                    zb4Var = zb4Var2;
                    if (unsafe4.compareAndSwapObject(zb4Var2, r, (Object) null, runnable2)) {
                        break loop0;
                    }
                    if (unsafe4.getObjectVolatile(zb4Var, j) == null) {
                        this = zb4Var;
                        runnable = runnable2;
                    }
                }
                this = zb4Var;
                runnable = runnable2;
            } else {
                zb4Var = this;
                runnable2 = runnable;
                if (objectVolatile instanceof br6) {
                    br6 br6Var = (br6) objectVolatile;
                    int a = br6Var.a(runnable2);
                    if (a == 0) {
                        break;
                    }
                    if (a == 1) {
                        br6 c = br6Var.c();
                        do {
                            unsafe2 = cz.a;
                            if (!unsafe2.compareAndSwapObject(zb4Var, r, objectVolatile, c)) {
                            }
                        } while (unsafe2.getObjectVolatile(zb4Var, j) == objectVolatile);
                    } else if (a == 2) {
                        break;
                    }
                    this = zb4Var;
                    runnable = runnable2;
                } else {
                    if (objectVolatile == alf.b) {
                        break;
                    }
                    br6 br6Var2 = new br6(8, true);
                    br6Var2.a((Runnable) objectVolatile);
                    br6Var2.a(runnable2);
                    do {
                        unsafe = cz.a;
                        if (unsafe.compareAndSwapObject(zb4Var, r, objectVolatile, br6Var2)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(zb4Var, j) == objectVolatile);
                    this = zb4Var;
                    runnable = runnable2;
                }
            }
        }
        return false;
    }

    public abstract Thread q();

    public final boolean r() {
        ju juVar = this.e;
        if (juVar != null ? juVar.isEmpty() : true) {
            Unsafe unsafe = cz.a;
            yb4 yb4Var = (yb4) unsafe.getObjectVolatile(this, h);
            if (yb4Var != null && yb4Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof br6) {
                    long longVolatile = unsafe.getLongVolatile((br6) objectVolatile, br6.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == alf.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void s(long j, xb4 xb4Var) {
        mg3.w.t(j, xb4Var);
    }

    @Override // ub4
    public void shutdown() {
        dy2 dy2Var;
        Unsafe unsafe;
        xb4 d;
        zud.a.set(null);
        cz.a.putIntVolatile(this, n, 1);
        dy2 dy2Var2 = alf.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = cz.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                dy2Var = dy2Var2;
                if (!(objectVolatile instanceof br6)) {
                    if (objectVolatile == dy2Var) {
                        break;
                    }
                    br6 br6Var = new br6(8, true);
                    br6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = cz.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, br6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    dy2Var2 = dy2Var;
                } else {
                    ((br6) objectVolatile).b();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = cz.a;
                    dy2Var = dy2Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, dy2Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        dy2Var2 = dy2Var;
                    }
                }
                dy2Var2 = dy2Var;
            }
        }
        while (l() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            yb4 yb4Var = (yb4) cz.a.getObjectVolatile(this, h);
            if (yb4Var == null) {
                return;
            }
            synchronized (yb4Var) {
                d = yb4Var.b() > 0 ? yb4Var.d(0) : null;
            }
            if (d == null) {
                return;
            } else {
                s(nanoTime, d);
            }
        }
    }

    public final void t(long j, xb4 xb4Var) {
        zb4 zb4Var;
        int c;
        Unsafe unsafe;
        Thread q;
        long j2 = h;
        Unsafe unsafe2 = cz.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            zb4Var = this;
            c = 1;
        } else {
            yb4 yb4Var = (yb4) unsafe2.getObjectVolatile(this, j2);
            if (yb4Var == null) {
                yb4 yb4Var2 = new yb4();
                yb4Var2.c = j;
                while (true) {
                    unsafe = cz.a;
                    zb4Var = this;
                    if (unsafe.compareAndSwapObject(zb4Var, h, (Object) null, yb4Var2) || unsafe.getObjectVolatile(zb4Var, j2) != null) {
                        break;
                    } else {
                        this = zb4Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(zb4Var, j2);
                objectVolatile.getClass();
                yb4Var = (yb4) objectVolatile;
                unsafe2 = unsafe;
            } else {
                zb4Var = this;
            }
            c = xb4Var.c(j, yb4Var, zb4Var);
        }
        if (c != 0) {
            if (c == 1) {
                zb4Var.s(j, xb4Var);
                return;
            } else {
                if (c != 2) {
                    dld.b("unexpected result");
                    return;
                }
                return;
            }
        }
        yb4 yb4Var3 = (yb4) unsafe2.getObjectVolatile(zb4Var, j2);
        if (yb4Var3 != null) {
            synchronized (yb4Var3) {
                xb4[] xb4VarArr = yb4Var3.a;
                r12 = xb4VarArr != null ? xb4VarArr[0] : null;
            }
        }
        if (r12 != xb4Var || Thread.currentThread() == (q = zb4Var.q())) {
            return;
        }
        LockSupport.unpark(q);
    }
}
