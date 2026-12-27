// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wwg extends hch {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public wwg(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // hch
    public final void a(cah cahVar, cah cahVar2) {
        this.b.lazySet(cahVar, cahVar2);
    }

    @Override // hch
    public final void b(cah cahVar, Thread thread) {
        this.a.lazySet(cahVar, thread);
    }

    @Override // hch
    public final boolean c(dfh dfhVar, lmg lmgVar, lmg lmgVar2) {
        return qfh.b(this.d, dfhVar, lmgVar, lmgVar2);
    }

    @Override // hch
    public final boolean d(dfh dfhVar, Object obj, Object obj2) {
        return qfh.b(this.e, dfhVar, obj, obj2);
    }

    @Override // hch
    public final boolean e(dfh dfhVar, cah cahVar, cah cahVar2) {
        return qfh.b(this.c, dfhVar, cahVar, cahVar2);
    }
}
