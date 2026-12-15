// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class x1f extends ugf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public x1f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // ugf
    public final void a(eff effVar, eff effVar2) {
        this.b.lazySet(effVar, effVar2);
    }

    @Override // ugf
    public final void b(eff effVar, Thread thread) {
        this.a.lazySet(effVar, thread);
    }

    @Override // ugf
    public final boolean c(ekf ekfVar, mre mreVar, mre mreVar2) {
        return oif.a(this.d, ekfVar, mreVar, mreVar2);
    }

    @Override // ugf
    public final boolean d(ekf ekfVar, Object obj, Object obj2) {
        return oif.a(this.e, ekfVar, obj, obj2);
    }

    @Override // ugf
    public final boolean e(ekf ekfVar, eff effVar, eff effVar2) {
        return oif.a(this.c, ekfVar, effVar, effVar2);
    }
}
