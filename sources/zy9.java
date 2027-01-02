// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class zy9 extends er2 implements qp7 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(zy9.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long f = iy.a.objectFieldOffset(zy9.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long d;

    public zy9(long j, zy9 zy9Var, int i) {
        super(zy9Var);
        this.d = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // er2
    public final boolean d() {
        return iy.a.getIntVolatile(this, f) == g() && c() != null;
    }

    public final boolean f() {
        return e.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, uw2 uw2Var);

    public final void i() {
        if (e.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        while (true) {
            Unsafe unsafe = iy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == this.g() && this.c() != null) {
                return false;
            }
            zy9 zy9Var = this;
            if (unsafe.compareAndSwapInt(zy9Var, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = zy9Var;
        }
    }
}
