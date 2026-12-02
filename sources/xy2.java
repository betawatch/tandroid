// default package

import java.io.Closeable;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class xy2 implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(xy2.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(xy2.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(xy2.class, "_isTerminated$volatile");
    public static final yd3 w = new yd3("NOT_IN_STACK", (byte) 2);
    private volatile /* synthetic */ int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile /* synthetic */ long controlState$volatile;
    public final String d;
    public final r25 e;
    public final r25 f;
    public final li9 h;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public xy2(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i < 1) {
            wka.h(nf4.o(i, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            wka.h(m00.h(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            wka.h(nf4.o(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            wka.h(zo8.n(j, "Idle worker keep alive time ", " must be positive"));
            throw null;
        }
        this.e = new r25();
        this.f = new r25();
        this.h = new li9((i + 1) << 1);
        this.controlState$volatile = i << 42;
        this._isTerminated$volatile = 0;
    }

    public final int a() {
        synchronized (this.h) {
            if (s.get(this) != 0) {
                return -1;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater = r;
            long j = atomicLongFieldUpdater.get(this);
            int i = (int) (j & 2097151);
            int i2 = i - ((int) ((j & 4398044413952L) >> 21));
            if (i2 < 0) {
                i2 = 0;
            }
            if (i2 >= this.a) {
                return 0;
            }
            if (i >= this.b) {
                return 0;
            }
            int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
            if (i3 <= 0 || this.h.b(i3) != null) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            vy2 vy2Var = new vy2(this, i3);
            this.h.c(i3, vy2Var);
            if (i3 != ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int i4 = i2 + 1;
            vy2Var.start();
            return i4;
        }
    }

    public final void b(Runnable runnable, boolean z) {
        zob cpbVar;
        wy2 wy2Var;
        dpb.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof zob) {
            cpbVar = (zob) runnable;
            cpbVar.a = nanoTime;
            cpbVar.b = z;
        } else {
            cpbVar = new cpb(nanoTime, z, runnable);
        }
        boolean z2 = cpbVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        long addAndGet = z2 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        vy2 vy2Var = currentThread instanceof vy2 ? (vy2) currentThread : null;
        if (vy2Var == null || vy2Var.n != this) {
            vy2Var = null;
        }
        if (vy2Var != null && (wy2Var = vy2Var.c) != wy2.e && (cpbVar.b || wy2Var != wy2.b)) {
            vy2Var.h = true;
            z8d z8dVar = vy2Var.a;
            z8dVar.getClass();
            cpbVar = (zob) dx.a(z8d.f, z8dVar, cpbVar);
            if (cpbVar != null) {
                AtomicReferenceArray atomicReferenceArray = z8dVar.a;
                if (z8dVar.a() != 127) {
                    if (cpbVar.b) {
                        z8d.c.incrementAndGet(z8dVar);
                    }
                    int intVolatile = dx.a.getIntVolatile(z8dVar, z8d.g) & or7.K1;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, cpbVar);
                    z8d.b.incrementAndGet(z8dVar);
                }
            }
            cpbVar = null;
        }
        if (cpbVar != null) {
            if (!(cpbVar.b ? this.f.a(cpbVar) : this.e.a(cpbVar))) {
                throw new RejectedExecutionException(m00.k(new StringBuilder(), this.d, " was terminated"));
            }
        }
        if (z2) {
            if (e() || d(addAndGet)) {
                return;
            }
            e();
            return;
        }
        if (e() || d(atomicLongFieldUpdater.get(this))) {
            return;
        }
        e();
    }

    public final void c(vy2 vy2Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = vy2Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        }
                        if (c == null) {
                            i3 = 0;
                            break;
                        }
                        vy2 vy2Var2 = (vy2) c;
                        int b = vy2Var2.b();
                        if (b != 0) {
                            i3 = b;
                            break;
                        }
                        c = vy2Var2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                long j3 = j2 | i3;
                xy2 xy2Var = this;
                if (atomicLongFieldUpdater.compareAndSet(xy2Var, j, j3)) {
                    return;
                } else {
                    this = xy2Var;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0082, code lost:
    
        if (r1 == null) goto L37;
     */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() {
        int i;
        zob zobVar;
        if (s.compareAndSet(this, 0, 1)) {
            Thread currentThread = Thread.currentThread();
            vy2 vy2Var = currentThread instanceof vy2 ? (vy2) currentThread : null;
            if (vy2Var == null || vy2Var.n != this) {
                vy2Var = null;
            }
            synchronized (this.h) {
                i = (int) (r.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object b = this.h.b(i2);
                    b.getClass();
                    vy2 vy2Var2 = (vy2) b;
                    if (vy2Var2 != vy2Var) {
                        while (vy2Var2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(vy2Var2);
                            vy2Var2.join(10000L);
                        }
                        z8d z8dVar = vy2Var2.a;
                        r25 r25Var = this.f;
                        z8dVar.getClass();
                        zob zobVar2 = (zob) dx.a(z8d.f, z8dVar, null);
                        if (zobVar2 != null) {
                            r25Var.a(zobVar2);
                        }
                        while (true) {
                            zob b2 = z8dVar.b();
                            if (b2 == null) {
                                break;
                            } else {
                                r25Var.a(b2);
                            }
                        }
                    }
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.f.b();
            this.e.b();
            while (true) {
                if (vy2Var != null) {
                    zobVar = vy2Var.a(true);
                }
                zobVar = (zob) this.e.d();
                if (zobVar == null && (zobVar = (zob) this.f.d()) == null) {
                    break;
                }
                try {
                    zobVar.run();
                } catch (Throwable th) {
                    Thread currentThread2 = Thread.currentThread();
                    currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
                }
            }
            if (vy2Var != null) {
                vy2Var.h(wy2.e);
            }
            n.set(this, 0L);
            r.set(this, 0L);
        }
    }

    public final boolean d(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.a;
        if (i < i2) {
            int a = a();
            if (a == 1 && i2 > 1) {
                a();
            }
            if (a > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean e() {
        xy2 xy2Var;
        yd3 yd3Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            vy2 vy2Var = (vy2) this.h.b((int) (2097151 & j));
            if (vy2Var == null) {
                vy2Var = null;
                xy2Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = vy2Var.c();
                while (true) {
                    yd3Var = w;
                    if (c == yd3Var) {
                        i = -1;
                        break;
                    }
                    if (c == null) {
                        i = 0;
                        break;
                    }
                    vy2 vy2Var2 = (vy2) c;
                    i = vy2Var2.b();
                    if (i != 0) {
                        break;
                    }
                    c = vy2Var2.c();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (i >= 0) {
                    xy2 xy2Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(xy2Var2, j, j2 | i);
                    xy2Var = xy2Var2;
                    if (compareAndSet) {
                        vy2Var.g(yd3Var);
                    }
                    this = xy2Var;
                } else {
                    continue;
                }
            }
            if (vy2Var == null) {
                return false;
            }
            if (vy2.r.compareAndSet(vy2Var, -1, 0)) {
                LockSupport.unpark(vy2Var);
                return true;
            }
            this = xy2Var;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable, false);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        li9 li9Var = this.h;
        int a = li9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            vy2 vy2Var = (vy2) li9Var.b(i6);
            if (vy2Var != null) {
                z8d z8dVar = vy2Var.a;
                z8dVar.getClass();
                Object objectVolatile = dx.a.getObjectVolatile(z8dVar, z8d.f);
                int a2 = z8dVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = vy2Var.c.ordinal();
                if (ordinal == 0) {
                    i++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(a2);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (ordinal == 1) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(a2);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (ordinal == 2) {
                    i3++;
                } else if (ordinal == 3) {
                    i4++;
                    if (a2 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(a2);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (ordinal != 4) {
                        throw new cr2();
                    }
                    i5++;
                }
            }
        }
        long j = r.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.d);
        sb4.append('@');
        sb4.append(ra3.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        et2.v(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        et2.v(sb4, i2, ", parked = ", i3, ", dormant = ");
        et2.v(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.e.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i7 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
