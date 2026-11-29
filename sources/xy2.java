// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xy2 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(xy2.class, "workerCtl$volatile");
    public static final /* synthetic */ long s = fy.a.objectFieldOffset(xy2.class.getDeclaredField("workerCtl$volatile"));
    public final p6d a;
    public final hb9 b;
    public yy2 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final /* synthetic */ zy2 n;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public xy2(zy2 zy2Var, int i) {
        this.n = zy2Var;
        setDaemon(true);
        setContextClassLoader(zy2.class.getClassLoader());
        this.a = new p6d();
        this.b = new hb9();
        this.c = yy2.d;
        this.nextParkedWorker = zy2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final wmb a(boolean z) {
        wmb e;
        wmb e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        yy2 yy2Var = this.c;
        zy2 zy2Var = this.n;
        wmb wmbVar = null;
        p6d p6dVar = this.a;
        yy2 yy2Var2 = yy2.a;
        if (yy2Var != yy2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = zy2.r;
            do {
                j = atomicLongFieldUpdater.get(zy2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    p6dVar.getClass();
                    long j2 = p6d.f;
                    loop1: while (true) {
                        unsafe = fy.a;
                        wmb wmbVar2 = (wmb) unsafe.getObjectVolatile(p6dVar, j2);
                        if (wmbVar2 == null || !wmbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = fy.a;
                            if (unsafe2.compareAndSwapObject(p6dVar, p6d.f, wmbVar2, (Object) null)) {
                                wmbVar = wmbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(p6dVar, j2) == wmbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(p6dVar, p6d.e);
                    int intVolatile2 = unsafe.getIntVolatile(p6dVar, p6d.g);
                    while (true) {
                        if (intVolatile == intVolatile2 || fy.a.getIntVolatile(p6dVar, p6d.d) == 0) {
                            break;
                        }
                        intVolatile2--;
                        wmb c = p6dVar.c(intVolatile2, true);
                        if (c != null) {
                            wmbVar = c;
                            break;
                        }
                    }
                    if (wmbVar != null) {
                        return wmbVar;
                    }
                    wmb wmbVar3 = (wmb) zy2Var.f.d();
                    return wmbVar3 == null ? i(1) : wmbVar3;
                }
            } while (!zy2.r.compareAndSet(zy2Var, j, j - 4398046511104L));
            this.c = yy2Var2;
        }
        if (z) {
            boolean z2 = d(zy2Var.a << 1) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            p6dVar.getClass();
            wmb wmbVar4 = (wmb) fy.a(p6d.f, p6dVar, null);
            if (wmbVar4 == null) {
                wmbVar4 = p6dVar.b();
            }
            if (wmbVar4 != null) {
                return wmbVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            wmb e3 = e();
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

    public final wmb e() {
        int d = d(2);
        zy2 zy2Var = this.n;
        v15 v15Var = zy2Var.f;
        v15 v15Var2 = zy2Var.e;
        if (d == 0) {
            wmb wmbVar = (wmb) v15Var2.d();
            return wmbVar != null ? wmbVar : (wmb) v15Var.d();
        }
        wmb wmbVar2 = (wmb) v15Var.d();
        return wmbVar2 != null ? wmbVar2 : (wmb) v15Var2.d();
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

    public final boolean h(yy2 yy2Var) {
        yy2 yy2Var2 = this.c;
        boolean z = yy2Var2 == yy2.a;
        if (z) {
            zy2.r.addAndGet(this.n, 4398046511104L);
        }
        if (yy2Var2 != yy2Var) {
            this.c = yy2Var;
        }
        return z;
    }

    public final wmb i(int i) {
        int i2;
        long j;
        wmb wmbVar;
        long j2;
        long j3;
        Unsafe unsafe;
        int i3 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = zy2.r;
        zy2 zy2Var = this.n;
        int i4 = (int) (atomicLongFieldUpdater.get(zy2Var) & 2097151);
        wmb wmbVar2 = null;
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
            xy2 xy2Var = (xy2) zy2Var.h.b(d);
            if (xy2Var == null || xy2Var == this) {
                i2 = i4;
            } else {
                p6d p6dVar = xy2Var.a;
                if (i3 == 3) {
                    wmbVar = p6dVar.b();
                    i2 = i4;
                    j = 0;
                } else {
                    p6dVar.getClass();
                    Unsafe unsafe2 = fy.a;
                    int intVolatile = unsafe2.getIntVolatile(p6dVar, p6d.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(p6dVar, p6d.g);
                    boolean z = i3 == 1;
                    while (true) {
                        if (intVolatile == intVolatile2) {
                            i2 = i4;
                            break;
                        }
                        if (z) {
                            i2 = i4;
                            if (fy.a.getIntVolatile(p6dVar, p6d.d) == 0) {
                                break;
                            }
                        } else {
                            i2 = i4;
                        }
                        int i6 = intVolatile + 1;
                        wmb c = p6dVar.c(intVolatile, z);
                        if (c != null) {
                            wmbVar = c;
                            break;
                        }
                        intVolatile = i6;
                        i4 = i2;
                    }
                    wmbVar = wmbVar2;
                }
                hb9 hb9Var = this.b;
                if (wmbVar != null) {
                    hb9Var.a = wmbVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = p6d.f;
                    while (true) {
                        wmb wmbVar3 = (wmb) fy.a.getObjectVolatile(p6dVar, j5);
                        if (wmbVar3 == null) {
                            break;
                        }
                        if (((wmbVar3.b ? 1 : 2) & i) == 0) {
                            break;
                        }
                        anb.f.getClass();
                        p6d p6dVar2 = p6dVar;
                        long nanoTime = System.nanoTime() - wmbVar3.a;
                        long j6 = anb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = fy.a;
                            if (unsafe.compareAndSwapObject(p6dVar2, p6d.f, wmbVar3, (Object) null)) {
                                hb9Var.a = wmbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(p6dVar2, j5) == wmbVar3);
                        p6dVar = p6dVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    wmb wmbVar4 = (wmb) hb9Var.a;
                    hb9Var.a = null;
                    return wmbVar4;
                }
                if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
            wmbVar2 = null;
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
        yy2 yy2Var;
        loop0: while (true) {
            boolean z = false;
            while (zy2.s.get(this.n) == 0) {
                yy2 yy2Var2 = this.c;
                yy2 yy2Var3 = yy2.e;
                if (yy2Var2 == yy2Var3) {
                    break loop0;
                }
                wmb a = a(this.h);
                if (a != null) {
                    this.e = 0L;
                    zy2 zy2Var = this.n;
                    this.d = 0L;
                    if (this.c == yy2.c) {
                        this.c = yy2.b;
                    }
                    if (a.b) {
                        if (h(yy2.b) && !zy2Var.e() && !zy2Var.d(zy2.r.get(zy2Var))) {
                            zy2Var.e();
                        }
                        try {
                            a.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        zy2.r.addAndGet(zy2Var, -2097152L);
                        if (this.c != yy2Var3) {
                            this.c = yy2.d;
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
                        ky5 ky5Var = zy2.w;
                        if (obj != ky5Var) {
                            int i = -1;
                            fy.a.putIntVolatile(this, s, -1);
                            while (this.nextParkedWorker != zy2.w) {
                                Unsafe unsafe = fy.a;
                                long j = s;
                                if (unsafe.getIntVolatile(this, j) == i) {
                                    zy2 zy2Var2 = this.n;
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = zy2.s;
                                    if (atomicIntegerFieldUpdater.get(zy2Var2) == 0) {
                                        yy2 yy2Var4 = this.c;
                                        yy2 yy2Var5 = yy2.e;
                                        if (yy2Var4 != yy2Var5) {
                                            h(yy2.c);
                                            Thread.interrupted();
                                            if (this.d == 0) {
                                                yy2Var = yy2Var5;
                                                this.d = System.nanoTime() + this.n.c;
                                            } else {
                                                yy2Var = yy2Var5;
                                            }
                                            LockSupport.parkNanos(this.n.c);
                                            if (System.nanoTime() - this.d >= 0) {
                                                this.d = 0L;
                                                zy2 zy2Var3 = this.n;
                                                synchronized (zy2Var3.h) {
                                                    if (!(atomicIntegerFieldUpdater.get(zy2Var3) != 0)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater = zy2.r;
                                                        if (((int) (atomicLongFieldUpdater.get(zy2Var3) & 2097151)) > zy2Var3.a) {
                                                            if (unsafe.compareAndSwapInt(this, j, -1, 1)) {
                                                                int i2 = this.indexInArray;
                                                                f(0);
                                                                zy2Var3.c(this, i2, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(zy2Var3) & 2097151);
                                                                if (andDecrement != i2) {
                                                                    Object b = zy2Var3.h.b(andDecrement);
                                                                    b.getClass();
                                                                    xy2 xy2Var = (xy2) b;
                                                                    zy2Var3.h.c(i2, xy2Var);
                                                                    xy2Var.f(i2);
                                                                    zy2Var3.c(xy2Var, andDecrement, i2);
                                                                }
                                                                zy2Var3.h.c(andDecrement, null);
                                                                this.c = yy2Var;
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
                            zy2 zy2Var4 = this.n;
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = zy2.n;
                            if (this.nextParkedWorker == ky5Var) {
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(zy2Var4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = zy2Var4.h.b((int) (j2 & 2097151));
                                    zy2 zy2Var5 = zy2Var4;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                    if (!atomicLongFieldUpdater3.compareAndSet(zy2Var5, j2, ((j2 + 2097152) & (-2097152)) | i3)) {
                                        atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                        zy2Var4 = zy2Var5;
                                    }
                                }
                            }
                        }
                    } else if (z) {
                        h(yy2.c);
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
        h(yy2.e);
    }
}
