// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class y0g {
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
        Unsafe unsafe = ny.a;
        f = unsafe.objectFieldOffset(y0g.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(y0g.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(y0g.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(y0g.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(y0g.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(y0g.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return ny.a.getIntVolatile(this, g) - ny.a.getIntVolatile(this, e);
    }

    public final wee b() {
        wee weeVar;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & yv7.K1;
            y0g y0gVar = this;
            if (unsafe.compareAndSwapInt(y0gVar, j, intVolatile, intVolatile + 1) && (weeVar = (wee) y0gVar.a.getAndSet(i, null)) != null) {
                if (weeVar.b) {
                    c.decrementAndGet(y0gVar);
                }
                return weeVar;
            }
            this = y0gVar;
        }
    }

    public final wee c(int i, boolean z) {
        int i2 = i & yv7.K1;
        AtomicReferenceArray atomicReferenceArray = this.a;
        wee weeVar = (wee) atomicReferenceArray.get(i2);
        if (weeVar != null && weeVar.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, weeVar, null)) {
                if (atomicReferenceArray.get(i2) != weeVar) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return weeVar;
        }
        return null;
    }
}
