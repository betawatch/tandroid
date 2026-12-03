// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class y9d {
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
        Unsafe unsafe = qx.a;
        f = unsafe.objectFieldOffset(y9d.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(y9d.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(y9d.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(y9d.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(y9d.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(y9d.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return qx.a.getIntVolatile(this, g) - qx.a.getIntVolatile(this, e);
    }

    public final spb b() {
        spb spbVar;
        while (true) {
            Unsafe unsafe = qx.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & es7.K1;
            y9d y9dVar = this;
            if (unsafe.compareAndSwapInt(y9dVar, j, intVolatile, intVolatile + 1) && (spbVar = (spb) y9dVar.a.getAndSet(i, null)) != null) {
                if (spbVar.b) {
                    c.decrementAndGet(y9dVar);
                }
                return spbVar;
            }
            this = y9dVar;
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
