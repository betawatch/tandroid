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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vz2 implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(vz2.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(vz2.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(vz2.class, "_isTerminated$volatile");
    public static final xu5 w = new xu5("NOT_IN_STACK");
    private volatile /* synthetic */ int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile /* synthetic */ long controlState$volatile;
    public final String d;
    public final b45 e;
    public final b45 f;
    public final sk9 h;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public vz2(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i < 1) {
            dma.i(xg4.n(i, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            dma.i(f10.h(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            dma.i(xg4.n(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            dma.i(er8.n(j, "Idle worker keep alive time ", " must be positive"));
            throw null;
        }
        this.e = new b45();
        this.f = new b45();
        this.h = new sk9((i + 1) << 1);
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
            tz2 tz2Var = new tz2(this, i3);
            this.h.c(i3, tz2Var);
            if (i3 != ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int i4 = i2 + 1;
            tz2Var.start();
            return i4;
        }
    }

    public final void b(Runnable runnable, boolean z) {
        mrb prbVar;
        uz2 uz2Var;
        qrb.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof mrb) {
            prbVar = (mrb) runnable;
            prbVar.a = nanoTime;
            prbVar.b = z;
        } else {
            prbVar = new prb(nanoTime, z, runnable);
        }
        boolean z2 = prbVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        long addAndGet = z2 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        tz2 tz2Var = currentThread instanceof tz2 ? (tz2) currentThread : null;
        if (tz2Var == null || tz2Var.n != this) {
            tz2Var = null;
        }
        if (tz2Var != null && (uz2Var = tz2Var.c) != uz2.e && (prbVar.b || uz2Var != uz2.b)) {
            tz2Var.h = true;
            sbd sbdVar = tz2Var.a;
            sbdVar.getClass();
            prbVar = (mrb) wx.a(sbd.f, sbdVar, prbVar);
            if (prbVar != null) {
                AtomicReferenceArray atomicReferenceArray = sbdVar.a;
                if (sbdVar.a() != 127) {
                    if (prbVar.b) {
                        sbd.c.incrementAndGet(sbdVar);
                    }
                    int intVolatile = wx.a.getIntVolatile(sbdVar, sbd.g) & yt7.K1;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, prbVar);
                    sbd.b.incrementAndGet(sbdVar);
                }
            }
            prbVar = null;
        }
        if (prbVar != null) {
            if (!(prbVar.b ? this.f.a(prbVar) : this.e.a(prbVar))) {
                throw new RejectedExecutionException(f10.k(new StringBuilder(), this.d, " was terminated"));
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

    public final void c(tz2 tz2Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = tz2Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        }
                        if (c == null) {
                            i3 = 0;
                            break;
                        }
                        tz2 tz2Var2 = (tz2) c;
                        int b = tz2Var2.b();
                        if (b != 0) {
                            i3 = b;
                            break;
                        }
                        c = tz2Var2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                long j3 = j2 | i3;
                vz2 vz2Var = this;
                if (atomicLongFieldUpdater.compareAndSet(vz2Var, j, j3)) {
                    return;
                } else {
                    this = vz2Var;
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
        mrb mrbVar;
        if (s.compareAndSet(this, 0, 1)) {
            Thread currentThread = Thread.currentThread();
            tz2 tz2Var = currentThread instanceof tz2 ? (tz2) currentThread : null;
            if (tz2Var == null || tz2Var.n != this) {
                tz2Var = null;
            }
            synchronized (this.h) {
                i = (int) (r.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object b = this.h.b(i2);
                    b.getClass();
                    tz2 tz2Var2 = (tz2) b;
                    if (tz2Var2 != tz2Var) {
                        while (tz2Var2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(tz2Var2);
                            tz2Var2.join(10000L);
                        }
                        sbd sbdVar = tz2Var2.a;
                        b45 b45Var = this.f;
                        sbdVar.getClass();
                        mrb mrbVar2 = (mrb) wx.a(sbd.f, sbdVar, null);
                        if (mrbVar2 != null) {
                            b45Var.a(mrbVar2);
                        }
                        while (true) {
                            mrb b2 = sbdVar.b();
                            if (b2 == null) {
                                break;
                            } else {
                                b45Var.a(b2);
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
                if (tz2Var != null) {
                    mrbVar = tz2Var.a(true);
                }
                mrbVar = (mrb) this.e.d();
                if (mrbVar == null && (mrbVar = (mrb) this.f.d()) == null) {
                    break;
                }
                try {
                    mrbVar.run();
                } catch (Throwable th) {
                    Thread currentThread2 = Thread.currentThread();
                    currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
                }
            }
            if (tz2Var != null) {
                tz2Var.h(uz2.e);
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
        vz2 vz2Var;
        xu5 xu5Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            tz2 tz2Var = (tz2) this.h.b((int) (2097151 & j));
            if (tz2Var == null) {
                tz2Var = null;
                vz2Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = tz2Var.c();
                while (true) {
                    xu5Var = w;
                    if (c == xu5Var) {
                        i = -1;
                        break;
                    }
                    if (c == null) {
                        i = 0;
                        break;
                    }
                    tz2 tz2Var2 = (tz2) c;
                    i = tz2Var2.b();
                    if (i != 0) {
                        break;
                    }
                    c = tz2Var2.c();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (i >= 0) {
                    vz2 vz2Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(vz2Var2, j, j2 | i);
                    vz2Var = vz2Var2;
                    if (compareAndSet) {
                        tz2Var.g(xu5Var);
                    }
                    this = vz2Var;
                } else {
                    continue;
                }
            }
            if (tz2Var == null) {
                return false;
            }
            if (tz2.r.compareAndSet(tz2Var, -1, 0)) {
                LockSupport.unpark(tz2Var);
                return true;
            }
            this = vz2Var;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable, false);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        sk9 sk9Var = this.h;
        int a = sk9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            tz2 tz2Var = (tz2) sk9Var.b(i6);
            if (tz2Var != null) {
                sbd sbdVar = tz2Var.a;
                sbdVar.getClass();
                Object objectVolatile = wx.a.getObjectVolatile(sbdVar, sbd.f);
                int a2 = sbdVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = tz2Var.c.ordinal();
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
                        throw new ur2();
                    }
                    i5++;
                }
            }
        }
        long j = r.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.d);
        sb4.append('@');
        sb4.append(pb3.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        gu2.v(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        gu2.v(sb4, i2, ", parked = ", i3, ", dormant = ");
        gu2.v(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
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
