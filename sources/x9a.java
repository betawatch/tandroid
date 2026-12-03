// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class x9a extends s4a {
    public final /* synthetic */ AtomicReferenceArray g;

    public x9a(long j, x9a x9aVar, int i) {
        super(j, x9aVar, i);
        this.g = new AtomicReferenceArray(w9a.f);
    }

    @Override // s4a
    public final int g() {
        return w9a.f;
    }

    @Override // s4a
    public final void h(int i, kz2 kz2Var) {
        this.g.set(i, w9a.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
