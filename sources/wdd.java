// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class wdd {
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
        Unsafe unsafe = cy.a;
        f = unsafe.objectFieldOffset(wdd.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(wdd.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(wdd.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(wdd.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(wdd.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(wdd.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return cy.a.getIntVolatile(this, g) - cy.a.getIntVolatile(this, e);
    }

    public final ptb b() {
        ptb ptbVar;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & ov7.K1;
            wdd wddVar = this;
            if (unsafe.compareAndSwapInt(wddVar, j, intVolatile, intVolatile + 1) && (ptbVar = (ptb) wddVar.a.getAndSet(i, null)) != null) {
                if (ptbVar.b) {
                    c.decrementAndGet(wddVar);
                }
                return ptbVar;
            }
            this = wddVar;
        }
    }

    public final ptb c(int i, boolean z) {
        int i2 = i & ov7.K1;
        AtomicReferenceArray atomicReferenceArray = this.a;
        ptb ptbVar = (ptb) atomicReferenceArray.get(i2);
        if (ptbVar != null && ptbVar.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, ptbVar, null)) {
                if (atomicReferenceArray.get(i2) != ptbVar) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return ptbVar;
        }
        return null;
    }
}
