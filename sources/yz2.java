// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class yz2 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(yz2.class, "workerCtl$volatile");
    public static final /* synthetic */ long s = cy.a.objectFieldOffset(yz2.class.getDeclaredField("workerCtl$volatile"));
    public final lcd a;
    public final sg9 b;
    public zz2 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final /* synthetic */ a03 n;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public yz2(a03 a03Var, int i) {
        this.n = a03Var;
        setDaemon(true);
        setContextClassLoader(a03.class.getClassLoader());
        this.a = new lcd();
        this.b = new sg9();
        this.c = zz2.d;
        this.nextParkedWorker = a03.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final hsb a(boolean z) {
        hsb e;
        hsb e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        zz2 zz2Var = this.c;
        a03 a03Var = this.n;
        hsb hsbVar = null;
        lcd lcdVar = this.a;
        zz2 zz2Var2 = zz2.a;
        if (zz2Var != zz2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = a03.r;
            do {
                j = atomicLongFieldUpdater.get(a03Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    lcdVar.getClass();
                    long j2 = lcd.f;
                    loop1: while (true) {
                        unsafe = cy.a;
                        hsb hsbVar2 = (hsb) unsafe.getObjectVolatile(lcdVar, j2);
                        if (hsbVar2 == null || !hsbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = cy.a;
                            if (unsafe2.compareAndSwapObject(lcdVar, lcd.f, hsbVar2, (Object) null)) {
                                hsbVar = hsbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(lcdVar, j2) == hsbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(lcdVar, lcd.e);
                    int intVolatile2 = unsafe.getIntVolatile(lcdVar, lcd.g);
                    while (true) {
                        if (intVolatile == intVolatile2 || cy.a.getIntVolatile(lcdVar, lcd.d) == 0) {
                            break;
                        }
                        intVolatile2--;
                        hsb c = lcdVar.c(intVolatile2, true);
                        if (c != null) {
                            hsbVar = c;
                            break;
                        }
                    }
                    if (hsbVar != null) {
                        return hsbVar;
                    }
                    hsb hsbVar3 = (hsb) a03Var.f.d();
                    return hsbVar3 == null ? i(1) : hsbVar3;
                }
            } while (!a03.r.compareAndSet(a03Var, j, j - 4398046511104L));
            this.c = zz2Var2;
        }
        if (z) {
            boolean z2 = d(a03Var.a << 1) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            lcdVar.getClass();
            hsb hsbVar4 = (hsb) cy.a(lcd.f, lcdVar, null);
            if (hsbVar4 == null) {
                hsbVar4 = lcdVar.b();
            }
            if (hsbVar4 != null) {
                return hsbVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            hsb e3 = e();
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

    public final hsb e() {
        int d = d(2);
        a03 a03Var = this.n;
        g55 g55Var = a03Var.f;
        g55 g55Var2 = a03Var.e;
        if (d == 0) {
            hsb hsbVar = (hsb) g55Var2.d();
            return hsbVar != null ? hsbVar : (hsb) g55Var.d();
        }
        hsb hsbVar2 = (hsb) g55Var.d();
        return hsbVar2 != null ? hsbVar2 : (hsb) g55Var2.d();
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

    public final boolean h(zz2 zz2Var) {
        zz2 zz2Var2 = this.c;
        boolean z = zz2Var2 == zz2.a;
        if (z) {
            a03.r.addAndGet(this.n, 4398046511104L);
        }
        if (zz2Var2 != zz2Var) {
            this.c = zz2Var;
        }
        return z;
    }

    public final hsb i(int i) {
        int i2;
        long j;
        hsb hsbVar;
        long j2;
        long j3;
        Unsafe unsafe;
        int i3 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = a03.r;
        a03 a03Var = this.n;
        int i4 = (int) (atomicLongFieldUpdater.get(a03Var) & 2097151);
        hsb hsbVar2 = null;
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
            yz2 yz2Var = (yz2) a03Var.h.b(d);
            if (yz2Var == null || yz2Var == this) {
                i2 = i4;
            } else {
                lcd lcdVar = yz2Var.a;
                if (i3 == 3) {
                    hsbVar = lcdVar.b();
                    i2 = i4;
                    j = 0;
                } else {
                    lcdVar.getClass();
                    Unsafe unsafe2 = cy.a;
                    int intVolatile = unsafe2.getIntVolatile(lcdVar, lcd.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(lcdVar, lcd.g);
                    boolean z = i3 == 1;
                    while (true) {
                        if (intVolatile == intVolatile2) {
                            i2 = i4;
                            break;
                        }
                        if (z) {
                            i2 = i4;
                            if (cy.a.getIntVolatile(lcdVar, lcd.d) == 0) {
                                break;
                            }
                        } else {
                            i2 = i4;
                        }
                        int i6 = intVolatile + 1;
                        hsb c = lcdVar.c(intVolatile, z);
                        if (c != null) {
                            hsbVar = c;
                            break;
                        }
                        intVolatile = i6;
                        i4 = i2;
                    }
                    hsbVar = hsbVar2;
                }
                sg9 sg9Var = this.b;
                if (hsbVar != null) {
                    sg9Var.a = hsbVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = lcd.f;
                    while (true) {
                        hsb hsbVar3 = (hsb) cy.a.getObjectVolatile(lcdVar, j5);
                        if (hsbVar3 == null) {
                            break;
                        }
                        if (((hsbVar3.b ? 1 : 2) & i) == 0) {
                            break;
                        }
                        lsb.f.getClass();
                        lcd lcdVar2 = lcdVar;
                        long nanoTime = System.nanoTime() - hsbVar3.a;
                        long j6 = lsb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = cy.a;
                            if (unsafe.compareAndSwapObject(lcdVar2, lcd.f, hsbVar3, (Object) null)) {
                                sg9Var.a = hsbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(lcdVar2, j5) == hsbVar3);
                        lcdVar = lcdVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    hsb hsbVar4 = (hsb) sg9Var.a;
                    sg9Var.a = null;
                    return hsbVar4;
                }
                if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
            hsbVar2 = null;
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
        zz2 zz2Var;
        loop0: while (true) {
            boolean z = false;
            while (a03.s.get(this.n) == 0) {
                zz2 zz2Var2 = this.c;
                zz2 zz2Var3 = zz2.e;
                if (zz2Var2 == zz2Var3) {
                    break loop0;
                }
                hsb a = a(this.h);
                if (a != null) {
                    this.e = 0L;
                    a03 a03Var = this.n;
                    this.d = 0L;
                    if (this.c == zz2.c) {
                        this.c = zz2.b;
                    }
                    if (a.b) {
                        if (h(zz2.b) && !a03Var.e() && !a03Var.d(a03.r.get(a03Var))) {
                            a03Var.e();
                        }
                        try {
                            a.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        a03.r.addAndGet(a03Var, -2097152L);
                        if (this.c != zz2Var3) {
                            this.c = zz2.d;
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
                        sv2 sv2Var = a03.w;
                        if (obj != sv2Var) {
                            int i = -1;
                            cy.a.putIntVolatile(this, s, -1);
                            while (this.nextParkedWorker != a03.w) {
                                Unsafe unsafe = cy.a;
                                long j = s;
                                if (unsafe.getIntVolatile(this, j) == i) {
                                    a03 a03Var2 = this.n;
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = a03.s;
                                    if (atomicIntegerFieldUpdater.get(a03Var2) == 0) {
                                        zz2 zz2Var4 = this.c;
                                        zz2 zz2Var5 = zz2.e;
                                        if (zz2Var4 != zz2Var5) {
                                            h(zz2.c);
                                            Thread.interrupted();
                                            if (this.d == 0) {
                                                zz2Var = zz2Var5;
                                                this.d = System.nanoTime() + this.n.c;
                                            } else {
                                                zz2Var = zz2Var5;
                                            }
                                            LockSupport.parkNanos(this.n.c);
                                            if (System.nanoTime() - this.d >= 0) {
                                                this.d = 0L;
                                                a03 a03Var3 = this.n;
                                                synchronized (a03Var3.h) {
                                                    if (!(atomicIntegerFieldUpdater.get(a03Var3) != 0)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater = a03.r;
                                                        if (((int) (atomicLongFieldUpdater.get(a03Var3) & 2097151)) > a03Var3.a) {
                                                            if (unsafe.compareAndSwapInt(this, j, -1, 1)) {
                                                                int i2 = this.indexInArray;
                                                                f(0);
                                                                a03Var3.c(this, i2, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(a03Var3) & 2097151);
                                                                if (andDecrement != i2) {
                                                                    Object b = a03Var3.h.b(andDecrement);
                                                                    b.getClass();
                                                                    yz2 yz2Var = (yz2) b;
                                                                    a03Var3.h.c(i2, yz2Var);
                                                                    yz2Var.f(i2);
                                                                    a03Var3.c(yz2Var, andDecrement, i2);
                                                                }
                                                                a03Var3.h.c(andDecrement, null);
                                                                this.c = zz2Var;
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
                            a03 a03Var4 = this.n;
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = a03.n;
                            if (this.nextParkedWorker == sv2Var) {
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(a03Var4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = a03Var4.h.b((int) (j2 & 2097151));
                                    a03 a03Var5 = a03Var4;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                    if (!atomicLongFieldUpdater3.compareAndSet(a03Var5, j2, ((j2 + 2097152) & (-2097152)) | i3)) {
                                        atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                        a03Var4 = a03Var5;
                                    }
                                }
                            }
                        }
                    } else if (z) {
                        h(zz2.c);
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
        h(zz2.e);
    }
}
