// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vz2 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(vz2.class, "workerCtl$volatile");
    public static final /* synthetic */ long s = ay.a.objectFieldOffset(vz2.class.getDeclaredField("workerCtl$volatile"));
    public final dcd a;
    public final jg9 b;
    public wz2 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final /* synthetic */ xz2 n;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public vz2(xz2 xz2Var, int i) {
        this.n = xz2Var;
        setDaemon(true);
        setContextClassLoader(xz2.class.getClassLoader());
        this.a = new dcd();
        this.b = new jg9();
        this.c = wz2.d;
        this.nextParkedWorker = xz2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final dsb a(boolean z) {
        dsb e;
        dsb e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        wz2 wz2Var = this.c;
        xz2 xz2Var = this.n;
        dsb dsbVar = null;
        dcd dcdVar = this.a;
        wz2 wz2Var2 = wz2.a;
        if (wz2Var != wz2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = xz2.r;
            do {
                j = atomicLongFieldUpdater.get(xz2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    dcdVar.getClass();
                    long j2 = dcd.f;
                    loop1: while (true) {
                        unsafe = ay.a;
                        dsb dsbVar2 = (dsb) unsafe.getObjectVolatile(dcdVar, j2);
                        if (dsbVar2 == null || !dsbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = ay.a;
                            if (unsafe2.compareAndSwapObject(dcdVar, dcd.f, dsbVar2, (Object) null)) {
                                dsbVar = dsbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(dcdVar, j2) == dsbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(dcdVar, dcd.e);
                    int intVolatile2 = unsafe.getIntVolatile(dcdVar, dcd.g);
                    while (true) {
                        if (intVolatile == intVolatile2 || ay.a.getIntVolatile(dcdVar, dcd.d) == 0) {
                            break;
                        }
                        intVolatile2--;
                        dsb c = dcdVar.c(intVolatile2, true);
                        if (c != null) {
                            dsbVar = c;
                            break;
                        }
                    }
                    if (dsbVar != null) {
                        return dsbVar;
                    }
                    dsb dsbVar3 = (dsb) xz2Var.f.d();
                    return dsbVar3 == null ? i(1) : dsbVar3;
                }
            } while (!xz2.r.compareAndSet(xz2Var, j, j - 4398046511104L));
            this.c = wz2Var2;
        }
        if (z) {
            boolean z2 = d(xz2Var.a << 1) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            dcdVar.getClass();
            dsb dsbVar4 = (dsb) ay.a(dcd.f, dcdVar, null);
            if (dsbVar4 == null) {
                dsbVar4 = dcdVar.b();
            }
            if (dsbVar4 != null) {
                return dsbVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            dsb e3 = e();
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

    public final dsb e() {
        int d = d(2);
        xz2 xz2Var = this.n;
        g55 g55Var = xz2Var.f;
        g55 g55Var2 = xz2Var.e;
        if (d == 0) {
            dsb dsbVar = (dsb) g55Var2.d();
            return dsbVar != null ? dsbVar : (dsb) g55Var.d();
        }
        dsb dsbVar2 = (dsb) g55Var.d();
        return dsbVar2 != null ? dsbVar2 : (dsb) g55Var2.d();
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

    public final boolean h(wz2 wz2Var) {
        wz2 wz2Var2 = this.c;
        boolean z = wz2Var2 == wz2.a;
        if (z) {
            xz2.r.addAndGet(this.n, 4398046511104L);
        }
        if (wz2Var2 != wz2Var) {
            this.c = wz2Var;
        }
        return z;
    }

    public final dsb i(int i) {
        int i2;
        long j;
        dsb dsbVar;
        long j2;
        long j3;
        Unsafe unsafe;
        int i3 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = xz2.r;
        xz2 xz2Var = this.n;
        int i4 = (int) (atomicLongFieldUpdater.get(xz2Var) & 2097151);
        dsb dsbVar2 = null;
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
            vz2 vz2Var = (vz2) xz2Var.h.b(d);
            if (vz2Var == null || vz2Var == this) {
                i2 = i4;
            } else {
                dcd dcdVar = vz2Var.a;
                if (i3 == 3) {
                    dsbVar = dcdVar.b();
                    i2 = i4;
                    j = 0;
                } else {
                    dcdVar.getClass();
                    Unsafe unsafe2 = ay.a;
                    int intVolatile = unsafe2.getIntVolatile(dcdVar, dcd.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(dcdVar, dcd.g);
                    boolean z = i3 == 1;
                    while (true) {
                        if (intVolatile == intVolatile2) {
                            i2 = i4;
                            break;
                        }
                        if (z) {
                            i2 = i4;
                            if (ay.a.getIntVolatile(dcdVar, dcd.d) == 0) {
                                break;
                            }
                        } else {
                            i2 = i4;
                        }
                        int i6 = intVolatile + 1;
                        dsb c = dcdVar.c(intVolatile, z);
                        if (c != null) {
                            dsbVar = c;
                            break;
                        }
                        intVolatile = i6;
                        i4 = i2;
                    }
                    dsbVar = dsbVar2;
                }
                jg9 jg9Var = this.b;
                if (dsbVar != null) {
                    jg9Var.a = dsbVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = dcd.f;
                    while (true) {
                        dsb dsbVar3 = (dsb) ay.a.getObjectVolatile(dcdVar, j5);
                        if (dsbVar3 == null) {
                            break;
                        }
                        if (((dsbVar3.b ? 1 : 2) & i) == 0) {
                            break;
                        }
                        hsb.f.getClass();
                        dcd dcdVar2 = dcdVar;
                        long nanoTime = System.nanoTime() - dsbVar3.a;
                        long j6 = hsb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = ay.a;
                            if (unsafe.compareAndSwapObject(dcdVar2, dcd.f, dsbVar3, (Object) null)) {
                                jg9Var.a = dsbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(dcdVar2, j5) == dsbVar3);
                        dcdVar = dcdVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    dsb dsbVar4 = (dsb) jg9Var.a;
                    jg9Var.a = null;
                    return dsbVar4;
                }
                if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
            dsbVar2 = null;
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
        wz2 wz2Var;
        loop0: while (true) {
            boolean z = false;
            while (xz2.s.get(this.n) == 0) {
                wz2 wz2Var2 = this.c;
                wz2 wz2Var3 = wz2.e;
                if (wz2Var2 == wz2Var3) {
                    break loop0;
                }
                dsb a = a(this.h);
                if (a != null) {
                    this.e = 0L;
                    xz2 xz2Var = this.n;
                    this.d = 0L;
                    if (this.c == wz2.c) {
                        this.c = wz2.b;
                    }
                    if (a.b) {
                        if (h(wz2.b) && !xz2Var.e() && !xz2Var.d(xz2.r.get(xz2Var))) {
                            xz2Var.e();
                        }
                        try {
                            a.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        xz2.r.addAndGet(xz2Var, -2097152L);
                        if (this.c != wz2Var3) {
                            this.c = wz2.d;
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
                        qv2 qv2Var = xz2.w;
                        if (obj != qv2Var) {
                            int i = -1;
                            ay.a.putIntVolatile(this, s, -1);
                            while (this.nextParkedWorker != xz2.w) {
                                Unsafe unsafe = ay.a;
                                long j = s;
                                if (unsafe.getIntVolatile(this, j) == i) {
                                    xz2 xz2Var2 = this.n;
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = xz2.s;
                                    if (atomicIntegerFieldUpdater.get(xz2Var2) == 0) {
                                        wz2 wz2Var4 = this.c;
                                        wz2 wz2Var5 = wz2.e;
                                        if (wz2Var4 != wz2Var5) {
                                            h(wz2.c);
                                            Thread.interrupted();
                                            if (this.d == 0) {
                                                wz2Var = wz2Var5;
                                                this.d = System.nanoTime() + this.n.c;
                                            } else {
                                                wz2Var = wz2Var5;
                                            }
                                            LockSupport.parkNanos(this.n.c);
                                            if (System.nanoTime() - this.d >= 0) {
                                                this.d = 0L;
                                                xz2 xz2Var3 = this.n;
                                                synchronized (xz2Var3.h) {
                                                    if (!(atomicIntegerFieldUpdater.get(xz2Var3) != 0)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater = xz2.r;
                                                        if (((int) (atomicLongFieldUpdater.get(xz2Var3) & 2097151)) > xz2Var3.a) {
                                                            if (unsafe.compareAndSwapInt(this, j, -1, 1)) {
                                                                int i2 = this.indexInArray;
                                                                f(0);
                                                                xz2Var3.c(this, i2, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(xz2Var3) & 2097151);
                                                                if (andDecrement != i2) {
                                                                    Object b = xz2Var3.h.b(andDecrement);
                                                                    b.getClass();
                                                                    vz2 vz2Var = (vz2) b;
                                                                    xz2Var3.h.c(i2, vz2Var);
                                                                    vz2Var.f(i2);
                                                                    xz2Var3.c(vz2Var, andDecrement, i2);
                                                                }
                                                                xz2Var3.h.c(andDecrement, null);
                                                                this.c = wz2Var;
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
                            xz2 xz2Var4 = this.n;
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = xz2.n;
                            if (this.nextParkedWorker == qv2Var) {
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(xz2Var4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = xz2Var4.h.b((int) (j2 & 2097151));
                                    xz2 xz2Var5 = xz2Var4;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                    if (!atomicLongFieldUpdater3.compareAndSet(xz2Var5, j2, ((j2 + 2097152) & (-2097152)) | i3)) {
                                        atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                        xz2Var4 = xz2Var5;
                                    }
                                }
                            }
                        }
                    } else if (z) {
                        h(wz2.c);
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
        h(wz2.e);
    }
}
