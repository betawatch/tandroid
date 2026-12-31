// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class voi extends cmi {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public voi(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // cmi
    public final uoi a(api apiVar) {
        return (uoi) this.d.getAndSet(apiVar, uoi.d);
    }

    @Override // cmi
    public final yoi b(api apiVar) {
        return (yoi) this.c.getAndSet(apiVar, yoi.c);
    }

    @Override // cmi
    public final void c(yoi yoiVar, yoi yoiVar2) {
        this.b.lazySet(yoiVar, yoiVar2);
    }

    @Override // cmi
    public final void d(yoi yoiVar, Thread thread) {
        this.a.lazySet(yoiVar, thread);
    }

    @Override // cmi
    public final boolean e(api apiVar, uoi uoiVar, uoi uoiVar2) {
        return emi.a(this.d, apiVar, uoiVar, uoiVar2);
    }

    @Override // cmi
    public final boolean f(api apiVar, Object obj, Object obj2) {
        return emi.a(this.e, apiVar, obj, obj2);
    }

    @Override // cmi
    public final boolean g(api apiVar, yoi yoiVar, yoi yoiVar2) {
        return emi.a(this.c, apiVar, yoiVar, yoiVar2);
    }
}
