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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zy2 implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(zy2.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(zy2.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(zy2.class, "_isTerminated$volatile");
    public static final ky5 w = new ky5("NOT_IN_STACK", (byte) 1);
    private volatile /* synthetic */ int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile /* synthetic */ long controlState$volatile;
    public final String d;
    public final v15 e;
    public final v15 f;
    public final kg9 h;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public zy2(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i < 1) {
            vpa.c(te4.n(i, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            vpa.c(b10.h(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            vpa.c(te4.n(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            vpa.c(um8.n(j, "Idle worker keep alive time ", " must be positive"));
            throw null;
        }
        this.e = new v15();
        this.f = new v15();
        this.h = new kg9((i + 1) << 1);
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
            xy2 xy2Var = new xy2(this, i3);
            this.h.c(i3, xy2Var);
            if (i3 != ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int i4 = i2 + 1;
            xy2Var.start();
            return i4;
        }
    }

    public final void b(Runnable runnable, boolean z) {
        wmb zmbVar;
        yy2 yy2Var;
        anb.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof wmb) {
            zmbVar = (wmb) runnable;
            zmbVar.a = nanoTime;
            zmbVar.b = z;
        } else {
            zmbVar = new zmb(nanoTime, z, runnable);
        }
        boolean z2 = zmbVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        long addAndGet = z2 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        xy2 xy2Var = currentThread instanceof xy2 ? (xy2) currentThread : null;
        if (xy2Var == null || xy2Var.n != this) {
            xy2Var = null;
        }
        if (xy2Var != null && (yy2Var = xy2Var.c) != yy2.e && (zmbVar.b || yy2Var != yy2.b)) {
            xy2Var.h = true;
            p6d p6dVar = xy2Var.a;
            p6dVar.getClass();
            zmbVar = (wmb) fy.a(p6d.f, p6dVar, zmbVar);
            if (zmbVar != null) {
                AtomicReferenceArray atomicReferenceArray = p6dVar.a;
                if (p6dVar.a() != 127) {
                    if (zmbVar.b) {
                        p6d.c.incrementAndGet(p6dVar);
                    }
                    int intVolatile = fy.a.getIntVolatile(p6dVar, p6d.g) & op7.K1;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, zmbVar);
                    p6d.b.incrementAndGet(p6dVar);
                }
            }
            zmbVar = null;
        }
        if (zmbVar != null) {
            if (!(zmbVar.b ? this.f.a(zmbVar) : this.e.a(zmbVar))) {
                throw new RejectedExecutionException(b10.k(new StringBuilder(), this.d, " was terminated"));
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

    public final void c(xy2 xy2Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = xy2Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        }
                        if (c == null) {
                            i3 = 0;
                            break;
                        }
                        xy2 xy2Var2 = (xy2) c;
                        int b = xy2Var2.b();
                        if (b != 0) {
                            i3 = b;
                            break;
                        }
                        c = xy2Var2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                long j3 = j2 | i3;
                zy2 zy2Var = this;
                if (atomicLongFieldUpdater.compareAndSet(zy2Var, j, j3)) {
                    return;
                } else {
                    this = zy2Var;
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
        wmb wmbVar;
        if (s.compareAndSet(this, 0, 1)) {
            Thread currentThread = Thread.currentThread();
            xy2 xy2Var = currentThread instanceof xy2 ? (xy2) currentThread : null;
            if (xy2Var == null || xy2Var.n != this) {
                xy2Var = null;
            }
            synchronized (this.h) {
                i = (int) (r.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object b = this.h.b(i2);
                    b.getClass();
                    xy2 xy2Var2 = (xy2) b;
                    if (xy2Var2 != xy2Var) {
                        while (xy2Var2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(xy2Var2);
                            xy2Var2.join(10000L);
                        }
                        p6d p6dVar = xy2Var2.a;
                        v15 v15Var = this.f;
                        p6dVar.getClass();
                        wmb wmbVar2 = (wmb) fy.a(p6d.f, p6dVar, null);
                        if (wmbVar2 != null) {
                            v15Var.a(wmbVar2);
                        }
                        while (true) {
                            wmb b2 = p6dVar.b();
                            if (b2 == null) {
                                break;
                            } else {
                                v15Var.a(b2);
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
                if (xy2Var != null) {
                    wmbVar = xy2Var.a(true);
                }
                wmbVar = (wmb) this.e.d();
                if (wmbVar == null && (wmbVar = (wmb) this.f.d()) == null) {
                    break;
                }
                try {
                    wmbVar.run();
                } catch (Throwable th) {
                    Thread currentThread2 = Thread.currentThread();
                    currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
                }
            }
            if (xy2Var != null) {
                xy2Var.h(yy2.e);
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
        zy2 zy2Var;
        ky5 ky5Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            xy2 xy2Var = (xy2) this.h.b((int) (2097151 & j));
            if (xy2Var == null) {
                xy2Var = null;
                zy2Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = xy2Var.c();
                while (true) {
                    ky5Var = w;
                    if (c == ky5Var) {
                        i = -1;
                        break;
                    }
                    if (c == null) {
                        i = 0;
                        break;
                    }
                    xy2 xy2Var2 = (xy2) c;
                    i = xy2Var2.b();
                    if (i != 0) {
                        break;
                    }
                    c = xy2Var2.c();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (i >= 0) {
                    zy2 zy2Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(zy2Var2, j, j2 | i);
                    zy2Var = zy2Var2;
                    if (compareAndSet) {
                        xy2Var.g(ky5Var);
                    }
                    this = zy2Var;
                } else {
                    continue;
                }
            }
            if (xy2Var == null) {
                return false;
            }
            if (xy2.r.compareAndSet(xy2Var, -1, 0)) {
                LockSupport.unpark(xy2Var);
                return true;
            }
            this = zy2Var;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable, false);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        kg9 kg9Var = this.h;
        int a = kg9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            xy2 xy2Var = (xy2) kg9Var.b(i6);
            if (xy2Var != null) {
                p6d p6dVar = xy2Var.a;
                p6dVar.getClass();
                Object objectVolatile = fy.a.getObjectVolatile(p6dVar, p6d.f);
                int a2 = p6dVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = xy2Var.c.ordinal();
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
                        throw new fr2();
                    }
                    i5++;
                }
            }
        }
        long j = r.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.d);
        sb4.append('@');
        sb4.append(ta3.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        ht2.w(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        ht2.w(sb4, i2, ", parked = ", i3, ", dormant = ");
        ht2.w(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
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
