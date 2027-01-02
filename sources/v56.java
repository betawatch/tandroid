// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class v56 extends xw2 implements me3 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(v56.class, "runningWorkers$volatile");
    public static final /* synthetic */ long r = iy.a.objectFieldOffset(v56.class.getDeclaredField("runningWorkers$volatile"));
    public final /* synthetic */ me3 c;
    public final xw2 d;
    public final int e;
    public final rf6 f;
    public final Object h;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public v56(xw2 xw2Var, int i) {
        me3 me3Var = xw2Var instanceof me3 ? (me3) xw2Var : null;
        this.c = me3Var == null ? xa3.a : me3Var;
        this.d = xw2Var;
        this.e = i;
        this.f = new rf6();
        this.h = new Object();
    }

    @Override // me3
    public final vp3 a(long j, vze vzeVar, uw2 uw2Var) {
        return this.c.a(j, vzeVar, uw2Var);
    }

    @Override // me3
    public final void b(long j, rb1 rb1Var) {
        this.c.b(j, rb1Var);
    }

    @Override // xw2
    public final void d(uw2 uw2Var, Runnable runnable) {
        this.f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
        Unsafe unsafe = iy.a;
        long j = r;
        if (unsafe.getIntVolatile(this, j) < this.e) {
            synchronized (this.h) {
                if (unsafe.getIntVolatile(this, j) >= this.e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable i = i();
                if (i != null) {
                    this.d.d(this, new azg(this, i, false, (byte) 6));
                }
            }
        }
    }

    public final Runnable i() {
        while (true) {
            Runnable runnable = (Runnable) this.f.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.h) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    @Override // xw2
    public final String toString() {
        return this.d + ".limitedParallelism(" + this.e + ')';
    }
}
