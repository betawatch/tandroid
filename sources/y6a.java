// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class y6a extends rt2 implements au7 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(y6a.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long f = ay.a.objectFieldOffset(y6a.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long d;

    public y6a(long j, y6a y6aVar, int i) {
        super(y6aVar);
        this.d = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // rt2
    public final boolean d() {
        return ay.a.getIntVolatile(this, f) == g() && c() != null;
    }

    public final boolean f() {
        return e.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, qz2 qz2Var);

    public final void i() {
        if (e.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        while (true) {
            Unsafe unsafe = ay.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == this.g() && this.c() != null) {
                return false;
            }
            y6a y6aVar = this;
            if (unsafe.compareAndSwapInt(y6aVar, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = y6aVar;
        }
    }
}
