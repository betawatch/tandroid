// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class x9d {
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
        Unsafe unsafe = rx.a;
        f = unsafe.objectFieldOffset(x9d.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(x9d.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(x9d.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(x9d.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(x9d.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(x9d.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return rx.a.getIntVolatile(this, g) - rx.a.getIntVolatile(this, e);
    }

    public final spb b() {
        spb spbVar;
        while (true) {
            Unsafe unsafe = rx.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & es7.K1;
            x9d x9dVar = this;
            if (unsafe.compareAndSwapInt(x9dVar, j, intVolatile, intVolatile + 1) && (spbVar = (spb) x9dVar.a.getAndSet(i, null)) != null) {
                if (spbVar.b) {
                    c.decrementAndGet(x9dVar);
                }
                return spbVar;
            }
            this = x9dVar;
        }
    }

    public final spb c(int i, boolean z) {
        int i2 = i & es7.K1;
        AtomicReferenceArray atomicReferenceArray = this.a;
        spb spbVar = (spb) atomicReferenceArray.get(i2);
        if (spbVar != null && spbVar.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, spbVar, null)) {
                if (atomicReferenceArray.get(i2) != spbVar) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return spbVar;
        }
        return null;
    }
}
