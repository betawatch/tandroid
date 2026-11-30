// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class v7d {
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
        Unsafe unsafe = ex.a;
        f = unsafe.objectFieldOffset(v7d.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(v7d.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(v7d.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(v7d.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(v7d.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(v7d.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return ex.a.getIntVolatile(this, g) - ex.a.getIntVolatile(this, e);
    }

    public final snb b() {
        snb snbVar;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & lq7.K1;
            v7d v7dVar = this;
            if (unsafe.compareAndSwapInt(v7dVar, j, intVolatile, intVolatile + 1) && (snbVar = (snb) v7dVar.a.getAndSet(i, null)) != null) {
                if (snbVar.b) {
                    c.decrementAndGet(v7dVar);
                }
                return snbVar;
            }
            this = v7dVar;
        }
    }

    public final snb c(int i, boolean z) {
        int i2 = i & lq7.K1;
        AtomicReferenceArray atomicReferenceArray = this.a;
        snb snbVar = (snb) atomicReferenceArray.get(i2);
        if (snbVar != null && snbVar.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, snbVar, null)) {
                if (atomicReferenceArray.get(i2) != snbVar) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return snbVar;
        }
        return null;
    }
}
