// default package

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class yb4 extends tb4 implements ak3 {
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ int s = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = cz.a;
        r = unsafe.objectFieldOffset(yb4.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(yb4.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(yb4.class.getDeclaredField("_isCompleted$volatile"));
    }

    public tv3 a(long j, evd evdVar, b23 b23Var) {
        return mg3.a.a(j, evdVar, b23Var);
    }

    @Override // ak3
    public final void b(long j, sd1 sd1Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            ub4 ub4Var = new ub4(this, j2 + nanoTime, sd1Var);
            t(nanoTime, ub4Var);
            sd1Var.v(new nd1(ub4Var, (byte) 2));
        }
    }

    @Override // e23
    public final void d(b23 b23Var, Runnable runnable) {
        n(runnable);
    }

    @Override // tb4
    public final long l() {
        Unsafe unsafe;
        yb4 yb4Var;
        Unsafe unsafe2;
        Runnable runnable;
        wb4 wb4Var;
        cy2 cy2Var = tjf.b;
        long j = r;
        if (!m()) {
            o();
            loop0: while (true) {
                unsafe = cz.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile != null) {
                    if (!(objectVolatile instanceof zq6)) {
                        yb4Var = this;
                        if (objectVolatile == cy2Var) {
                            break;
                        }
                        do {
                            unsafe2 = cz.a;
                            if (unsafe2.compareAndSwapObject(yb4Var, r, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(yb4Var, j) == objectVolatile);
                        this = yb4Var;
                    } else {
                        zq6 zq6Var = (zq6) objectVolatile;
                        Object d = zq6Var.d();
                        if (d != zq6.e) {
                            Runnable runnable2 = (Runnable) d;
                            yb4Var = this;
                            runnable = runnable2;
                            unsafe2 = unsafe;
                            break;
                        }
                        zq6 c = zq6Var.c();
                        while (true) {
                            Unsafe unsafe3 = cz.a;
                            yb4Var = this;
                            if (!unsafe3.compareAndSwapObject(yb4Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(yb4Var, j) == objectVolatile) {
                                this = yb4Var;
                            }
                        }
                        this = yb4Var;
                    }
                } else {
                    yb4Var = this;
                    break;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            ju juVar = yb4Var.e;
            if (((juVar == null || juVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(yb4Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof zq6) {
                        long longVolatile = unsafe2.getLongVolatile((zq6) objectVolatile2, zq6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == cy2Var) {
                        return Long.MAX_VALUE;
                    }
                }
                xb4 xb4Var = (xb4) unsafe.getObjectVolatile(yb4Var, h);
                if (xb4Var != null) {
                    synchronized (xb4Var) {
                        wb4[] wb4VarArr = xb4Var.a;
                        wb4Var = wb4VarArr != null ? wb4VarArr[0] : null;
                    }
                    if (wb4Var != null) {
                        long nanoTime = wb4Var.a - System.nanoTime();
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
            lg3.w.n(runnable);
            return;
        }
        Thread q = q();
        if (Thread.currentThread() != q) {
            LockSupport.unpark(q);
        }
    }

    public final void o() {
        wb4 wb4Var;
        xb4 xb4Var = (xb4) cz.a.getObjectVolatile(this, h);
        if (xb4Var == null || xb4Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (xb4Var) {
                wb4[] wb4VarArr = xb4Var.a;
                wb4 wb4Var2 = wb4VarArr != null ? wb4VarArr[0] : null;
                if (wb4Var2 != null) {
                    wb4Var = ((nanoTime - wb4Var2.a) > 0L ? 1 : ((nanoTime - wb4Var2.a) == 0L ? 0 : -1)) >= 0 ? p(wb4Var2) : false ? xb4Var.d(0) : null;
                }
            }
        } while (wb4Var != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0075, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p(Runnable runnable) {
        yb4 yb4Var;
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
                    yb4 yb4Var2 = this;
                    runnable2 = runnable;
                    yb4Var = yb4Var2;
                    if (unsafe4.compareAndSwapObject(yb4Var2, r, (Object) null, runnable2)) {
                        break loop0;
                    }
                    if (unsafe4.getObjectVolatile(yb4Var, j) == null) {
                        this = yb4Var;
                        runnable = runnable2;
                    }
                }
                this = yb4Var;
                runnable = runnable2;
            } else {
                yb4Var = this;
                runnable2 = runnable;
                if (objectVolatile instanceof zq6) {
                    zq6 zq6Var = (zq6) objectVolatile;
                    int a = zq6Var.a(runnable2);
                    if (a == 0) {
                        break;
                    }
                    if (a == 1) {
                        zq6 c = zq6Var.c();
                        do {
                            unsafe2 = cz.a;
                            if (!unsafe2.compareAndSwapObject(yb4Var, r, objectVolatile, c)) {
                            }
                        } while (unsafe2.getObjectVolatile(yb4Var, j) == objectVolatile);
                    } else if (a == 2) {
                        break;
                    }
                    this = yb4Var;
                    runnable = runnable2;
                } else {
                    if (objectVolatile == tjf.b) {
                        break;
                    }
                    zq6 zq6Var2 = new zq6(8, true);
                    zq6Var2.a((Runnable) objectVolatile);
                    zq6Var2.a(runnable2);
                    do {
                        unsafe = cz.a;
                        if (unsafe.compareAndSwapObject(yb4Var, r, objectVolatile, zq6Var2)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(yb4Var, j) == objectVolatile);
                    this = yb4Var;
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
            xb4 xb4Var = (xb4) unsafe.getObjectVolatile(this, h);
            if (xb4Var != null && xb4Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof zq6) {
                    long longVolatile = unsafe.getLongVolatile((zq6) objectVolatile, zq6.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == tjf.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void s(long j, wb4 wb4Var) {
        lg3.w.t(j, wb4Var);
    }

    @Override // tb4
    public void shutdown() {
        cy2 cy2Var;
        Unsafe unsafe;
        wb4 d;
        ptd.a.set(null);
        cz.a.putIntVolatile(this, n, 1);
        cy2 cy2Var2 = tjf.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = cz.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                cy2Var = cy2Var2;
                if (!(objectVolatile instanceof zq6)) {
                    if (objectVolatile == cy2Var) {
                        break;
                    }
                    zq6 zq6Var = new zq6(8, true);
                    zq6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = cz.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, zq6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    cy2Var2 = cy2Var;
                } else {
                    ((zq6) objectVolatile).b();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = cz.a;
                    cy2Var = cy2Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, cy2Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        cy2Var2 = cy2Var;
                    }
                }
                cy2Var2 = cy2Var;
            }
        }
        while (l() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            xb4 xb4Var = (xb4) cz.a.getObjectVolatile(this, h);
            if (xb4Var == null) {
                return;
            }
            synchronized (xb4Var) {
                d = xb4Var.b() > 0 ? xb4Var.d(0) : null;
            }
            if (d == null) {
                return;
            } else {
                s(nanoTime, d);
            }
        }
    }

    public final void t(long j, wb4 wb4Var) {
        yb4 yb4Var;
        int c;
        Unsafe unsafe;
        Thread q;
        long j2 = h;
        Unsafe unsafe2 = cz.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            yb4Var = this;
            c = 1;
        } else {
            xb4 xb4Var = (xb4) unsafe2.getObjectVolatile(this, j2);
            if (xb4Var == null) {
                xb4 xb4Var2 = new xb4();
                xb4Var2.c = j;
                while (true) {
                    unsafe = cz.a;
                    yb4Var = this;
                    if (unsafe.compareAndSwapObject(yb4Var, h, (Object) null, xb4Var2) || unsafe.getObjectVolatile(yb4Var, j2) != null) {
                        break;
                    } else {
                        this = yb4Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(yb4Var, j2);
                objectVolatile.getClass();
                xb4Var = (xb4) objectVolatile;
                unsafe2 = unsafe;
            } else {
                yb4Var = this;
            }
            c = wb4Var.c(j, xb4Var, yb4Var);
        }
        if (c != 0) {
            if (c == 1) {
                yb4Var.s(j, wb4Var);
                return;
            } else {
                if (c != 2) {
                    ujd.b("unexpected result");
                    return;
                }
                return;
            }
        }
        xb4 xb4Var3 = (xb4) unsafe2.getObjectVolatile(yb4Var, j2);
        if (xb4Var3 != null) {
            synchronized (xb4Var3) {
                wb4[] wb4VarArr = xb4Var3.a;
                r12 = wb4VarArr != null ? wb4VarArr[0] : null;
            }
        }
        if (r12 != wb4Var || Thread.currentThread() == (q = yb4Var.q())) {
            return;
        }
        LockSupport.unpark(q);
    }
}
