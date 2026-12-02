// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class vy2 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(vy2.class, "workerCtl$volatile");
    public static final /* synthetic */ long s = dx.a.objectFieldOffset(vy2.class.getDeclaredField("workerCtl$volatile"));
    public final z8d a;
    public final jd9 b;
    public wy2 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final /* synthetic */ xy2 n;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public vy2(xy2 xy2Var, int i) {
        this.n = xy2Var;
        setDaemon(true);
        setContextClassLoader(xy2.class.getClassLoader());
        this.a = new z8d();
        this.b = new jd9();
        this.c = wy2.d;
        this.nextParkedWorker = xy2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final zob a(boolean z) {
        zob e;
        zob e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        wy2 wy2Var = this.c;
        xy2 xy2Var = this.n;
        zob zobVar = null;
        z8d z8dVar = this.a;
        wy2 wy2Var2 = wy2.a;
        if (wy2Var != wy2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = xy2.r;
            do {
                j = atomicLongFieldUpdater.get(xy2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    z8dVar.getClass();
                    long j2 = z8d.f;
                    loop1: while (true) {
                        unsafe = dx.a;
                        zob zobVar2 = (zob) unsafe.getObjectVolatile(z8dVar, j2);
                        if (zobVar2 == null || !zobVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = dx.a;
                            if (unsafe2.compareAndSwapObject(z8dVar, z8d.f, zobVar2, (Object) null)) {
                                zobVar = zobVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(z8dVar, j2) == zobVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(z8dVar, z8d.e);
                    int intVolatile2 = unsafe.getIntVolatile(z8dVar, z8d.g);
                    while (true) {
                        if (intVolatile == intVolatile2 || dx.a.getIntVolatile(z8dVar, z8d.d) == 0) {
                            break;
                        }
                        intVolatile2--;
                        zob c = z8dVar.c(intVolatile2, true);
                        if (c != null) {
                            zobVar = c;
                            break;
                        }
                    }
                    if (zobVar != null) {
                        return zobVar;
                    }
                    zob zobVar3 = (zob) xy2Var.f.d();
                    return zobVar3 == null ? i(1) : zobVar3;
                }
            } while (!xy2.r.compareAndSet(xy2Var, j, j - 4398046511104L));
            this.c = wy2Var2;
        }
        if (z) {
            boolean z2 = d(xy2Var.a << 1) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            z8dVar.getClass();
            zob zobVar4 = (zob) dx.a(z8d.f, z8dVar, null);
            if (zobVar4 == null) {
                zobVar4 = z8dVar.b();
            }
            if (zobVar4 != null) {
                return zobVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            zob e3 = e();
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

    public final zob e() {
        int d = d(2);
        xy2 xy2Var = this.n;
        r25 r25Var = xy2Var.f;
        r25 r25Var2 = xy2Var.e;
        if (d == 0) {
            zob zobVar = (zob) r25Var2.d();
            return zobVar != null ? zobVar : (zob) r25Var.d();
        }
        zob zobVar2 = (zob) r25Var.d();
        return zobVar2 != null ? zobVar2 : (zob) r25Var2.d();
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

    public final boolean h(wy2 wy2Var) {
        wy2 wy2Var2 = this.c;
        boolean z = wy2Var2 == wy2.a;
        if (z) {
            xy2.r.addAndGet(this.n, 4398046511104L);
        }
        if (wy2Var2 != wy2Var) {
            this.c = wy2Var;
        }
        return z;
    }

    public final zob i(int i) {
        int i2;
        long j;
        zob zobVar;
        long j2;
        long j3;
        Unsafe unsafe;
        int i3 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = xy2.r;
        xy2 xy2Var = this.n;
        int i4 = (int) (atomicLongFieldUpdater.get(xy2Var) & 2097151);
        zob zobVar2 = null;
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
            vy2 vy2Var = (vy2) xy2Var.h.b(d);
            if (vy2Var == null || vy2Var == this) {
                i2 = i4;
            } else {
                z8d z8dVar = vy2Var.a;
                if (i3 == 3) {
                    zobVar = z8dVar.b();
                    i2 = i4;
                    j = 0;
                } else {
                    z8dVar.getClass();
                    Unsafe unsafe2 = dx.a;
                    int intVolatile = unsafe2.getIntVolatile(z8dVar, z8d.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(z8dVar, z8d.g);
                    boolean z = i3 == 1;
                    while (true) {
                        if (intVolatile == intVolatile2) {
                            i2 = i4;
                            break;
                        }
                        if (z) {
                            i2 = i4;
                            if (dx.a.getIntVolatile(z8dVar, z8d.d) == 0) {
                                break;
                            }
                        } else {
                            i2 = i4;
                        }
                        int i6 = intVolatile + 1;
                        zob c = z8dVar.c(intVolatile, z);
                        if (c != null) {
                            zobVar = c;
                            break;
                        }
                        intVolatile = i6;
                        i4 = i2;
                    }
                    zobVar = zobVar2;
                }
                jd9 jd9Var = this.b;
                if (zobVar != null) {
                    jd9Var.a = zobVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = z8d.f;
                    while (true) {
                        zob zobVar3 = (zob) dx.a.getObjectVolatile(z8dVar, j5);
                        if (zobVar3 == null) {
                            break;
                        }
                        if (((zobVar3.b ? 1 : 2) & i) == 0) {
                            break;
                        }
                        dpb.f.getClass();
                        z8d z8dVar2 = z8dVar;
                        long nanoTime = System.nanoTime() - zobVar3.a;
                        long j6 = dpb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = dx.a;
                            if (unsafe.compareAndSwapObject(z8dVar2, z8d.f, zobVar3, (Object) null)) {
                                jd9Var.a = zobVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(z8dVar2, j5) == zobVar3);
                        z8dVar = z8dVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    zob zobVar4 = (zob) jd9Var.a;
                    jd9Var.a = null;
                    return zobVar4;
                }
                if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
            zobVar2 = null;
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
        wy2 wy2Var;
        loop0: while (true) {
            boolean z = false;
            while (xy2.s.get(this.n) == 0) {
                wy2 wy2Var2 = this.c;
                wy2 wy2Var3 = wy2.e;
                if (wy2Var2 == wy2Var3) {
                    break loop0;
                }
                zob a = a(this.h);
                if (a != null) {
                    this.e = 0L;
                    xy2 xy2Var = this.n;
                    this.d = 0L;
                    if (this.c == wy2.c) {
                        this.c = wy2.b;
                    }
                    if (a.b) {
                        if (h(wy2.b) && !xy2Var.e() && !xy2Var.d(xy2.r.get(xy2Var))) {
                            xy2Var.e();
                        }
                        try {
                            a.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        xy2.r.addAndGet(xy2Var, -2097152L);
                        if (this.c != wy2Var3) {
                            this.c = wy2.d;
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
                        yd3 yd3Var = xy2.w;
                        if (obj != yd3Var) {
                            int i = -1;
                            dx.a.putIntVolatile(this, s, -1);
                            while (this.nextParkedWorker != xy2.w) {
                                Unsafe unsafe = dx.a;
                                long j = s;
                                if (unsafe.getIntVolatile(this, j) == i) {
                                    xy2 xy2Var2 = this.n;
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = xy2.s;
                                    if (atomicIntegerFieldUpdater.get(xy2Var2) == 0) {
                                        wy2 wy2Var4 = this.c;
                                        wy2 wy2Var5 = wy2.e;
                                        if (wy2Var4 != wy2Var5) {
                                            h(wy2.c);
                                            Thread.interrupted();
                                            if (this.d == 0) {
                                                wy2Var = wy2Var5;
                                                this.d = System.nanoTime() + this.n.c;
                                            } else {
                                                wy2Var = wy2Var5;
                                            }
                                            LockSupport.parkNanos(this.n.c);
                                            if (System.nanoTime() - this.d >= 0) {
                                                this.d = 0L;
                                                xy2 xy2Var3 = this.n;
                                                synchronized (xy2Var3.h) {
                                                    if (!(atomicIntegerFieldUpdater.get(xy2Var3) != 0)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater = xy2.r;
                                                        if (((int) (atomicLongFieldUpdater.get(xy2Var3) & 2097151)) > xy2Var3.a) {
                                                            if (unsafe.compareAndSwapInt(this, j, -1, 1)) {
                                                                int i2 = this.indexInArray;
                                                                f(0);
                                                                xy2Var3.c(this, i2, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(xy2Var3) & 2097151);
                                                                if (andDecrement != i2) {
                                                                    Object b = xy2Var3.h.b(andDecrement);
                                                                    b.getClass();
                                                                    vy2 vy2Var = (vy2) b;
                                                                    xy2Var3.h.c(i2, vy2Var);
                                                                    vy2Var.f(i2);
                                                                    xy2Var3.c(vy2Var, andDecrement, i2);
                                                                }
                                                                xy2Var3.h.c(andDecrement, null);
                                                                this.c = wy2Var;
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
                            xy2 xy2Var4 = this.n;
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = xy2.n;
                            if (this.nextParkedWorker == yd3Var) {
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(xy2Var4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = xy2Var4.h.b((int) (j2 & 2097151));
                                    xy2 xy2Var5 = xy2Var4;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                    if (!atomicLongFieldUpdater3.compareAndSet(xy2Var5, j2, ((j2 + 2097152) & (-2097152)) | i3)) {
                                        atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                        xy2Var4 = xy2Var5;
                                    }
                                }
                            }
                        }
                    } else if (z) {
                        h(wy2.c);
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
        h(wy2.e);
    }
}
