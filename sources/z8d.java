// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class z8d {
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
        Unsafe unsafe = dx.a;
        f = unsafe.objectFieldOffset(z8d.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(z8d.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(z8d.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(z8d.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(z8d.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(z8d.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return dx.a.getIntVolatile(this, g) - dx.a.getIntVolatile(this, e);
    }

    public final zob b() {
        zob zobVar;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & or7.K1;
            z8d z8dVar = this;
            if (unsafe.compareAndSwapInt(z8dVar, j, intVolatile, intVolatile + 1) && (zobVar = (zob) z8dVar.a.getAndSet(i, null)) != null) {
                if (zobVar.b) {
                    c.decrementAndGet(z8dVar);
                }
                return zobVar;
            }
            this = z8dVar;
        }
    }

    public final zob c(int i, boolean z) {
        int i2 = i & or7.K1;
        AtomicReferenceArray atomicReferenceArray = this.a;
        zob zobVar = (zob) atomicReferenceArray.get(i2);
        if (zobVar != null && zobVar.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, zobVar, null)) {
                if (atomicReferenceArray.get(i2) != zobVar) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return zobVar;
        }
        return null;
    }
}
