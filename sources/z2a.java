// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class z2a extends xr2 implements up7 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(z2a.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long f = ex.a.objectFieldOffset(z2a.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long d;

    public z2a(long j, z2a z2aVar, int i) {
        super(z2aVar);
        this.d = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // xr2
    public final boolean d() {
        return ex.a.getIntVolatile(this, f) == g() && c() != null;
    }

    public final boolean f() {
        return e.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, xx2 xx2Var);

    public final void i() {
        if (e.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        while (true) {
            Unsafe unsafe = ex.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == this.g() && this.c() != null) {
                return false;
            }
            z2a z2aVar = this;
            if (unsafe.compareAndSwapInt(z2aVar, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = z2aVar;
        }
    }
}
