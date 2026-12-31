// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zx2 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(zx2.class, "workerCtl$volatile");
    public static final /* synthetic */ long s = jy.a.objectFieldOffset(zx2.class.getDeclaredField("workerCtl$volatile"));
    public final icg a;
    public final cd9 b;
    public ay2 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final /* synthetic */ by2 n;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public zx2(by2 by2Var, int i) {
        this.n = by2Var;
        setDaemon(true);
        setContextClassLoader(by2.class.getClassLoader());
        this.a = new icg();
        this.b = new cd9();
        this.c = ay2.d;
        this.nextParkedWorker = by2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final vqe a(boolean z) {
        vqe e;
        vqe e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        ay2 ay2Var = this.c;
        by2 by2Var = this.n;
        vqe vqeVar = null;
        icg icgVar = this.a;
        ay2 ay2Var2 = ay2.a;
        if (ay2Var != ay2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = by2.r;
            do {
                j = atomicLongFieldUpdater.get(by2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    icgVar.getClass();
                    long j2 = icg.f;
                    loop1: while (true) {
                        unsafe = jy.a;
                        vqe vqeVar2 = (vqe) unsafe.getObjectVolatile(icgVar, j2);
                        if (vqeVar2 == null || !vqeVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = jy.a;
                            if (unsafe2.compareAndSwapObject(icgVar, icg.f, vqeVar2, (Object) null)) {
                                vqeVar = vqeVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(icgVar, j2) == vqeVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(icgVar, icg.e);
                    int intVolatile2 = unsafe.getIntVolatile(icgVar, icg.g);
                    while (true) {
                        if (intVolatile == intVolatile2 || jy.a.getIntVolatile(icgVar, icg.d) == 0) {
                            break;
                        }
                        intVolatile2--;
                        vqe c = icgVar.c(intVolatile2, true);
                        if (c != null) {
                            vqeVar = c;
                            break;
                        }
                    }
                    if (vqeVar != null) {
                        return vqeVar;
                    }
                    vqe vqeVar3 = (vqe) by2Var.f.d();
                    return vqeVar3 == null ? i(1) : vqeVar3;
                }
            } while (!by2.r.compareAndSet(by2Var, j, j - 4398046511104L));
            this.c = ay2Var2;
        }
        if (z) {
            boolean z2 = d(by2Var.a << 1) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            icgVar.getClass();
            vqe vqeVar4 = (vqe) jy.a(icg.f, icgVar, null);
            if (vqeVar4 == null) {
                vqeVar4 = icgVar.b();
            }
            if (vqeVar4 != null) {
                return vqeVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            vqe e3 = e();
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

    public final vqe e() {
        int d = d(2);
        by2 by2Var = this.n;
        v45 v45Var = by2Var.f;
        v45 v45Var2 = by2Var.e;
        if (d == 0) {
            vqe vqeVar = (vqe) v45Var2.d();
            return vqeVar != null ? vqeVar : (vqe) v45Var.d();
        }
        vqe vqeVar2 = (vqe) v45Var.d();
        return vqeVar2 != null ? vqeVar2 : (vqe) v45Var2.d();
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

    public final boolean h(ay2 ay2Var) {
        ay2 ay2Var2 = this.c;
        boolean z = ay2Var2 == ay2.a;
        if (z) {
            by2.r.addAndGet(this.n, 4398046511104L);
        }
        if (ay2Var2 != ay2Var) {
            this.c = ay2Var;
        }
        return z;
    }

    public final vqe i(int i) {
        int i2;
        long j;
        vqe vqeVar;
        long j2;
        long j3;
        Unsafe unsafe;
        int i3 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = by2.r;
        by2 by2Var = this.n;
        int i4 = (int) (atomicLongFieldUpdater.get(by2Var) & 2097151);
        vqe vqeVar2 = null;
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
            zx2 zx2Var = (zx2) by2Var.h.b(d);
            if (zx2Var == null || zx2Var == this) {
                i2 = i4;
            } else {
                icg icgVar = zx2Var.a;
                if (i3 == 3) {
                    vqeVar = icgVar.b();
                    i2 = i4;
                    j = 0;
                } else {
                    icgVar.getClass();
                    Unsafe unsafe2 = jy.a;
                    int intVolatile = unsafe2.getIntVolatile(icgVar, icg.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(icgVar, icg.g);
                    boolean z = i3 == 1;
                    while (true) {
                        if (intVolatile == intVolatile2) {
                            i2 = i4;
                            break;
                        }
                        if (z) {
                            i2 = i4;
                            if (jy.a.getIntVolatile(icgVar, icg.d) == 0) {
                                break;
                            }
                        } else {
                            i2 = i4;
                        }
                        int i6 = intVolatile + 1;
                        vqe c = icgVar.c(intVolatile, z);
                        if (c != null) {
                            vqeVar = c;
                            break;
                        }
                        intVolatile = i6;
                        i4 = i2;
                    }
                    vqeVar = vqeVar2;
                }
                cd9 cd9Var = this.b;
                if (vqeVar != null) {
                    cd9Var.a = vqeVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = icg.f;
                    while (true) {
                        vqe vqeVar3 = (vqe) jy.a.getObjectVolatile(icgVar, j5);
                        if (vqeVar3 == null) {
                            break;
                        }
                        if (((vqeVar3.b ? 1 : 2) & i) == 0) {
                            break;
                        }
                        zqe.f.getClass();
                        icg icgVar2 = icgVar;
                        long nanoTime = System.nanoTime() - vqeVar3.a;
                        long j6 = zqe.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = jy.a;
                            if (unsafe.compareAndSwapObject(icgVar2, icg.f, vqeVar3, (Object) null)) {
                                cd9Var.a = vqeVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(icgVar2, j5) == vqeVar3);
                        icgVar = icgVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    vqe vqeVar4 = (vqe) cd9Var.a;
                    cd9Var.a = null;
                    return vqeVar4;
                }
                if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
            vqeVar2 = null;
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
        ay2 ay2Var;
        loop0: while (true) {
            boolean z = false;
            while (by2.s.get(this.n) == 0) {
                ay2 ay2Var2 = this.c;
                ay2 ay2Var3 = ay2.e;
                if (ay2Var2 == ay2Var3) {
                    break loop0;
                }
                vqe a = a(this.h);
                if (a != null) {
                    this.e = 0L;
                    by2 by2Var = this.n;
                    this.d = 0L;
                    if (this.c == ay2.c) {
                        this.c = ay2.b;
                    }
                    if (a.b) {
                        if (h(ay2.b) && !by2Var.f() && !by2Var.e(by2.r.get(by2Var))) {
                            by2Var.f();
                        }
                        try {
                            a.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        by2.r.addAndGet(by2Var, -2097152L);
                        if (this.c != ay2Var3) {
                            this.c = ay2.d;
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
                        xt2 xt2Var = by2.w;
                        if (obj != xt2Var) {
                            int i = -1;
                            jy.a.putIntVolatile(this, s, -1);
                            while (this.nextParkedWorker != by2.w) {
                                Unsafe unsafe = jy.a;
                                long j = s;
                                if (unsafe.getIntVolatile(this, j) == i) {
                                    by2 by2Var2 = this.n;
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = by2.s;
                                    if (atomicIntegerFieldUpdater.get(by2Var2) == 0) {
                                        ay2 ay2Var4 = this.c;
                                        ay2 ay2Var5 = ay2.e;
                                        if (ay2Var4 != ay2Var5) {
                                            h(ay2.c);
                                            Thread.interrupted();
                                            if (this.d == 0) {
                                                ay2Var = ay2Var5;
                                                this.d = System.nanoTime() + this.n.c;
                                            } else {
                                                ay2Var = ay2Var5;
                                            }
                                            LockSupport.parkNanos(this.n.c);
                                            if (System.nanoTime() - this.d >= 0) {
                                                this.d = 0L;
                                                by2 by2Var3 = this.n;
                                                synchronized (by2Var3.h) {
                                                    if (!(atomicIntegerFieldUpdater.get(by2Var3) != 0)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater = by2.r;
                                                        if (((int) (atomicLongFieldUpdater.get(by2Var3) & 2097151)) > by2Var3.a) {
                                                            if (unsafe.compareAndSwapInt(this, j, -1, 1)) {
                                                                int i2 = this.indexInArray;
                                                                f(0);
                                                                by2Var3.d(this, i2, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(by2Var3) & 2097151);
                                                                if (andDecrement != i2) {
                                                                    Object b = by2Var3.h.b(andDecrement);
                                                                    b.getClass();
                                                                    zx2 zx2Var = (zx2) b;
                                                                    by2Var3.h.c(i2, zx2Var);
                                                                    zx2Var.f(i2);
                                                                    by2Var3.d(zx2Var, andDecrement, i2);
                                                                }
                                                                by2Var3.h.c(andDecrement, null);
                                                                this.c = ay2Var;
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
                            by2 by2Var4 = this.n;
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = by2.n;
                            if (this.nextParkedWorker == xt2Var) {
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(by2Var4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = by2Var4.h.b((int) (j2 & 2097151));
                                    by2 by2Var5 = by2Var4;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                    if (!atomicLongFieldUpdater3.compareAndSet(by2Var5, j2, ((j2 + 2097152) & (-2097152)) | i3)) {
                                        atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                        by2Var4 = by2Var5;
                                    }
                                }
                            }
                        }
                    } else if (z) {
                        h(ay2.c);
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
        h(ay2.e);
    }
}
