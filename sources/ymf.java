// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ymf extends tff {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public ymf(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // tff
    public final xmf a(dnf dnfVar) {
        return (xmf) this.d.getAndSet(dnfVar, xmf.d);
    }

    @Override // tff
    public final bnf b(dnf dnfVar) {
        return (bnf) this.c.getAndSet(dnfVar, bnf.c);
    }

    @Override // tff
    public final void c(bnf bnfVar, bnf bnfVar2) {
        this.b.lazySet(bnfVar, bnfVar2);
    }

    @Override // tff
    public final void d(bnf bnfVar, Thread thread) {
        this.a.lazySet(bnfVar, thread);
    }

    @Override // tff
    public final boolean e(dnf dnfVar, xmf xmfVar, xmf xmfVar2) {
        return vff.a(this.d, dnfVar, xmfVar, xmfVar2);
    }

    @Override // tff
    public final boolean f(dnf dnfVar, Object obj, Object obj2) {
        return vff.a(this.e, dnfVar, obj, obj2);
    }

    @Override // tff
    public final boolean g(dnf dnfVar, bnf bnfVar, bnf bnfVar2) {
        return vff.a(this.c, dnfVar, bnfVar, bnfVar2);
    }
}
