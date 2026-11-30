// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vkf extends odf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public vkf(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // odf
    public final ukf a(alf alfVar) {
        return (ukf) this.d.getAndSet(alfVar, ukf.d);
    }

    @Override // odf
    public final ykf b(alf alfVar) {
        return (ykf) this.c.getAndSet(alfVar, ykf.c);
    }

    @Override // odf
    public final void c(ykf ykfVar, ykf ykfVar2) {
        this.b.lazySet(ykfVar, ykfVar2);
    }

    @Override // odf
    public final void d(ykf ykfVar, Thread thread) {
        this.a.lazySet(ykfVar, thread);
    }

    @Override // odf
    public final boolean e(alf alfVar, ukf ukfVar, ukf ukfVar2) {
        return qdf.a(this.d, alfVar, ukfVar, ukfVar2);
    }

    @Override // odf
    public final boolean f(alf alfVar, Object obj, Object obj2) {
        return qdf.a(this.e, alfVar, obj, obj2);
    }

    @Override // odf
    public final boolean g(alf alfVar, ykf ykfVar, ykf ykfVar2) {
        return qdf.a(this.c, alfVar, ykfVar, ykfVar2);
    }
}
