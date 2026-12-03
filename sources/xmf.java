// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class xmf extends sff {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public xmf(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // sff
    public final wmf a(cnf cnfVar) {
        return (wmf) this.d.getAndSet(cnfVar, wmf.d);
    }

    @Override // sff
    public final anf b(cnf cnfVar) {
        return (anf) this.c.getAndSet(cnfVar, anf.c);
    }

    @Override // sff
    public final void c(anf anfVar, anf anfVar2) {
        this.b.lazySet(anfVar, anfVar2);
    }

    @Override // sff
    public final void d(anf anfVar, Thread thread) {
        this.a.lazySet(anfVar, thread);
    }

    @Override // sff
    public final boolean e(cnf cnfVar, wmf wmfVar, wmf wmfVar2) {
        return uff.a(this.d, cnfVar, wmfVar, wmfVar2);
    }

    @Override // sff
    public final boolean f(cnf cnfVar, Object obj, Object obj2) {
        return uff.a(this.e, cnfVar, obj, obj2);
    }

    @Override // sff
    public final boolean g(cnf cnfVar, anf anfVar, anf anfVar2) {
        return uff.a(this.c, cnfVar, anfVar, anfVar2);
    }
}
