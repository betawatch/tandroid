// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class z8f {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b;
    public static final /* synthetic */ AtomicIntegerFieldUpdater c;
    public static final /* synthetic */ long d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    public final AtomicReferenceArray a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    static {
        Unsafe unsafe = cz.a;
        f = unsafe.objectFieldOffset(z8f.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(z8f.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(z8f.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(z8f.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(z8f.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(z8f.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return cz.a.getIntVolatile(this, g) - cz.a.getIntVolatile(this, e);
    }

    public final amd b() {
        amd amdVar;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & q28.K1;
            z8f z8fVar = this;
            if (unsafe.compareAndSwapInt(z8fVar, j, intVolatile, intVolatile + 1) && (amdVar = (amd) z8fVar.a.getAndSet(i, null)) != null) {
                if (amdVar.b) {
                    c.decrementAndGet(z8fVar);
                }
                return amdVar;
            }
            this = z8fVar;
        }
    }

    public final amd c(int i, boolean z) {
        int i2 = i & q28.K1;
        AtomicReferenceArray atomicReferenceArray = this.a;
        amd amdVar = (amd) atomicReferenceArray.get(i2);
        if (amdVar != null && amdVar.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, amdVar, null)) {
                if (atomicReferenceArray.get(i2) != amdVar) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return amdVar;
        }
        return null;
    }
}
