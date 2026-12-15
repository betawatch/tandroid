// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class wqf extends zjf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public wqf(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // zjf
    public final vqf a(brf brfVar) {
        return (vqf) this.d.getAndSet(brfVar, vqf.d);
    }

    @Override // zjf
    public final zqf b(brf brfVar) {
        return (zqf) this.c.getAndSet(brfVar, zqf.c);
    }

    @Override // zjf
    public final void c(zqf zqfVar, zqf zqfVar2) {
        this.b.lazySet(zqfVar, zqfVar2);
    }

    @Override // zjf
    public final void d(zqf zqfVar, Thread thread) {
        this.a.lazySet(zqfVar, thread);
    }

    @Override // zjf
    public final boolean e(brf brfVar, vqf vqfVar, vqf vqfVar2) {
        return rkf.b(this.d, brfVar, vqfVar, vqfVar2);
    }

    @Override // zjf
    public final boolean f(brf brfVar, Object obj, Object obj2) {
        return rkf.b(this.e, brfVar, obj, obj2);
    }

    @Override // zjf
    public final boolean g(brf brfVar, zqf zqfVar, zqf zqfVar2) {
        return rkf.b(this.c, brfVar, zqfVar, zqfVar2);
    }
}
