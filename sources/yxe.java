// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class yxe extends rcf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public yxe(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // rcf
    public final void a(gbf gbfVar, gbf gbfVar2) {
        this.b.lazySet(gbfVar, gbfVar2);
    }

    @Override // rcf
    public final void b(gbf gbfVar, Thread thread) {
        this.a.lazySet(gbfVar, thread);
    }

    @Override // rcf
    public final boolean c(ggf ggfVar, nne nneVar, nne nneVar2) {
        return aef.a(this.d, ggfVar, nneVar, nneVar2);
    }

    @Override // rcf
    public final boolean d(ggf ggfVar, Object obj, Object obj2) {
        return aef.a(this.e, ggfVar, obj, obj2);
    }

    @Override // rcf
    public final boolean e(ggf ggfVar, gbf gbfVar, gbf gbfVar2) {
        return aef.a(this.c, ggfVar, gbfVar, gbfVar2);
    }
}
