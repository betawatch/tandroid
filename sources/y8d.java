// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class y8d {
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
        f = unsafe.objectFieldOffset(y8d.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(y8d.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(y8d.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(y8d.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(y8d.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(y8d.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return dx.a.getIntVolatile(this, g) - dx.a.getIntVolatile(this, e);
    }

    public final yob b() {
        yob yobVar;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & nr7.K1;
            y8d y8dVar = this;
            if (unsafe.compareAndSwapInt(y8dVar, j, intVolatile, intVolatile + 1) && (yobVar = (yob) y8dVar.a.getAndSet(i, null)) != null) {
                if (yobVar.b) {
                    c.decrementAndGet(y8dVar);
                }
                return yobVar;
            }
            this = y8dVar;
        }
    }

    public final yob c(int i, boolean z) {
        int i2 = i & nr7.K1;
        AtomicReferenceArray atomicReferenceArray = this.a;
        yob yobVar = (yob) atomicReferenceArray.get(i2);
        if (yobVar != null && yobVar.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, yobVar, null)) {
                if (atomicReferenceArray.get(i2) != yobVar) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return yobVar;
        }
        return null;
    }
}
