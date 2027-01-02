// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zw2 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(zw2.class, "workerCtl$volatile");
    public static final /* synthetic */ long s = iy.a.objectFieldOffset(zw2.class.getDeclaredField("workerCtl$volatile"));
    public final fcg a;
    public final j99 b;
    public ax2 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final /* synthetic */ bx2 n;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public zw2(bx2 bx2Var, int i) {
        this.n = bx2Var;
        setDaemon(true);
        setContextClassLoader(bx2.class.getClassLoader());
        this.a = new fcg();
        this.b = new j99();
        this.c = ax2.d;
        this.nextParkedWorker = bx2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final are a(boolean z) {
        are e;
        are e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        ax2 ax2Var = this.c;
        bx2 bx2Var = this.n;
        are areVar = null;
        fcg fcgVar = this.a;
        ax2 ax2Var2 = ax2.a;
        if (ax2Var != ax2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = bx2.r;
            do {
                j = atomicLongFieldUpdater.get(bx2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    fcgVar.getClass();
                    long j2 = fcg.f;
                    loop1: while (true) {
                        unsafe = iy.a;
                        are areVar2 = (are) unsafe.getObjectVolatile(fcgVar, j2);
                        if (areVar2 == null || !areVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = iy.a;
                            if (unsafe2.compareAndSwapObject(fcgVar, fcg.f, areVar2, (Object) null)) {
                                areVar = areVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(fcgVar, j2) == areVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(fcgVar, fcg.e);
                    int intVolatile2 = unsafe.getIntVolatile(fcgVar, fcg.g);
                    while (true) {
                        if (intVolatile == intVolatile2 || iy.a.getIntVolatile(fcgVar, fcg.d) == 0) {
                            break;
                        }
                        intVolatile2--;
                        are c = fcgVar.c(intVolatile2, true);
                        if (c != null) {
                            areVar = c;
                            break;
                        }
                    }
                    if (areVar != null) {
                        return areVar;
                    }
                    are areVar3 = (are) bx2Var.f.d();
                    return areVar3 == null ? i(1) : areVar3;
                }
            } while (!bx2.r.compareAndSet(bx2Var, j, j - 4398046511104L));
            this.c = ax2Var2;
        }
        if (z) {
            boolean z2 = d(bx2Var.a << 1) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            fcgVar.getClass();
            are areVar4 = (are) iy.a(fcg.f, fcgVar, null);
            if (areVar4 == null) {
                areVar4 = fcgVar.b();
            }
            if (areVar4 != null) {
                return areVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            are e3 = e();
            if (e3 != null) {
                return e3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i) {
        int i2 = this.f;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.f = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i5 & i6 : (i5 & ConnectionsManager.DEFAULT_DATACENTER_ID) % i;
    }

    public final are e() {
        int d = d(2);
        bx2 bx2Var = this.n;
        z25 z25Var = bx2Var.f;
        z25 z25Var2 = bx2Var.e;
        if (d == 0) {
            are areVar = (are) z25Var2.d();
            return areVar != null ? areVar : (are) z25Var.d();
        }
        are areVar2 = (are) z25Var.d();
        return areVar2 != null ? areVar2 : (are) z25Var2.d();
    }

    public final void f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.n.d);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(ax2 ax2Var) {
        ax2 ax2Var2 = this.c;
        boolean z = ax2Var2 == ax2.a;
        if (z) {
            bx2.r.addAndGet(this.n, 4398046511104L);
        }
        if (ax2Var2 != ax2Var) {
            this.c = ax2Var;
        }
        return z;
    }

    public final are i(int i) {
        int i2;
        long j;
        are areVar;
        long j2;
        long j3;
        Unsafe unsafe;
        int i3 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = bx2.r;
        bx2 bx2Var = this.n;
        int i4 = (int) (atomicLongFieldUpdater.get(bx2Var) & 2097151);
        are areVar2 = null;
        if (i4 < 2) {
            return null;
        }
        int d = d(i4);
        int i5 = 0;
        long j4 = Long.MAX_VALUE;
        while (i5 < i4) {
            d++;
            if (d > i4) {
                d = 1;
            }
            zw2 zw2Var = (zw2) bx2Var.h.b(d);
            if (zw2Var == null || zw2Var == this) {
                i2 = i4;
            } else {
                fcg fcgVar = zw2Var.a;
                if (i3 == 3) {
                    areVar = fcgVar.b();
                    i2 = i4;
                    j = 0;
                } else {
                    fcgVar.getClass();
                    Unsafe unsafe2 = iy.a;
                    int intVolatile = unsafe2.getIntVolatile(fcgVar, fcg.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(fcgVar, fcg.g);
                    boolean z = i3 == 1;
                    while (true) {
                        if (intVolatile == intVolatile2) {
                            i2 = i4;
                            break;
                        }
                        if (z) {
                            i2 = i4;
                            if (iy.a.getIntVolatile(fcgVar, fcg.d) == 0) {
                                break;
                            }
                        } else {
                            i2 = i4;
                        }
                        int i6 = intVolatile + 1;
                        are c = fcgVar.c(intVolatile, z);
                        if (c != null) {
                            areVar = c;
                            break;
                        }
                        intVolatile = i6;
                        i4 = i2;
                    }
                    areVar = areVar2;
                }
                j99 j99Var = this.b;
                if (areVar != null) {
                    j99Var.a = areVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = fcg.f;
                    while (true) {
                        are areVar3 = (are) iy.a.getObjectVolatile(fcgVar, j5);
                        if (areVar3 == null) {
                            break;
                        }
                        if (((areVar3.b ? 1 : 2) & i) == 0) {
                            break;
                        }
                        ere.f.getClass();
                        fcg fcgVar2 = fcgVar;
                        long nanoTime = System.nanoTime() - areVar3.a;
                        long j6 = ere.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = iy.a;
                            if (unsafe.compareAndSwapObject(fcgVar2, fcg.f, areVar3, (Object) null)) {
                                j99Var.a = areVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(fcgVar2, j5) == areVar3);
                        fcgVar = fcgVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    are areVar4 = (are) j99Var.a;
                    j99Var.a = null;
                    return areVar4;
                }
                if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
            areVar2 = null;
        }
        if (j4 == Long.MAX_VALUE) {
            j4 = 0;
        }
        this.e = j4;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0004, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ax2 ax2Var;
        loop0: while (true) {
            boolean z = false;
            while (bx2.s.get(this.n) == 0) {
                ax2 ax2Var2 = this.c;
                ax2 ax2Var3 = ax2.e;
                if (ax2Var2 == ax2Var3) {
                    break loop0;
                }
                are a = a(this.h);
                if (a != null) {
                    this.e = 0L;
                    bx2 bx2Var = this.n;
                    this.d = 0L;
                    if (this.c == ax2.c) {
                        this.c = ax2.b;
                    }
                    if (a.b) {
                        if (h(ax2.b) && !bx2Var.f() && !bx2Var.e(bx2.r.get(bx2Var))) {
                            bx2Var.f();
                        }
                        try {
                            a.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        bx2.r.addAndGet(bx2Var, -2097152L);
                        if (this.c != ax2Var3) {
                            this.c = ax2.d;
                        }
                    } else {
                        try {
                            a.run();
                        } catch (Throwable th2) {
                            Thread currentThread2 = Thread.currentThread();
                            currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th2);
                        }
                    }
                } else {
                    this.h = false;
                    if (this.e == 0) {
                        Object obj = this.nextParkedWorker;
                        za4 za4Var = bx2.w;
                        if (obj != za4Var) {
                            int i = -1;
                            iy.a.putIntVolatile(this, s, -1);
                            while (this.nextParkedWorker != bx2.w) {
                                Unsafe unsafe = iy.a;
                                long j = s;
                                if (unsafe.getIntVolatile(this, j) == i) {
                                    bx2 bx2Var2 = this.n;
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = bx2.s;
                                    if (atomicIntegerFieldUpdater.get(bx2Var2) == 0) {
                                        ax2 ax2Var4 = this.c;
                                        ax2 ax2Var5 = ax2.e;
                                        if (ax2Var4 != ax2Var5) {
                                            h(ax2.c);
                                            Thread.interrupted();
                                            if (this.d == 0) {
                                                ax2Var = ax2Var5;
                                                this.d = System.nanoTime() + this.n.c;
                                            } else {
                                                ax2Var = ax2Var5;
                                            }
                                            LockSupport.parkNanos(this.n.c);
                                            if (System.nanoTime() - this.d >= 0) {
                                                this.d = 0L;
                                                bx2 bx2Var3 = this.n;
                                                synchronized (bx2Var3.h) {
                                                    if (!(atomicIntegerFieldUpdater.get(bx2Var3) != 0)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater = bx2.r;
                                                        if (((int) (atomicLongFieldUpdater.get(bx2Var3) & 2097151)) > bx2Var3.a) {
                                                            if (unsafe.compareAndSwapInt(this, j, -1, 1)) {
                                                                int i2 = this.indexInArray;
                                                                f(0);
                                                                bx2Var3.d(this, i2, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(bx2Var3) & 2097151);
                                                                if (andDecrement != i2) {
                                                                    Object b = bx2Var3.h.b(andDecrement);
                                                                    b.getClass();
                                                                    zw2 zw2Var = (zw2) b;
                                                                    bx2Var3.h.c(i2, zw2Var);
                                                                    zw2Var.f(i2);
                                                                    bx2Var3.d(zw2Var, andDecrement, i2);
                                                                }
                                                                bx2Var3.h.c(andDecrement, null);
                                                                this.c = ax2Var;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            i = -1;
                                        }
                                    }
                                }
                            }
                        } else {
                            bx2 bx2Var4 = this.n;
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = bx2.n;
                            if (this.nextParkedWorker == za4Var) {
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(bx2Var4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = bx2Var4.h.b((int) (j2 & 2097151));
                                    bx2 bx2Var5 = bx2Var4;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                    if (!atomicLongFieldUpdater3.compareAndSet(bx2Var5, j2, ((j2 + 2097152) & (-2097152)) | i3)) {
                                        atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                        bx2Var4 = bx2Var5;
                                    }
                                }
                            }
                        }
                    } else if (z) {
                        h(ax2.c);
                        Thread.interrupted();
                        LockSupport.parkNanos(this.e);
                        this.e = 0L;
                    } else {
                        z = true;
                    }
                }
            }
            break loop0;
        }
        h(ax2.e);
    }
}
