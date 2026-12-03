// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class w9a extends r4a {
    public final /* synthetic */ AtomicReferenceArray g;

    public w9a(long j, w9a w9aVar, int i) {
        super(j, w9aVar, i);
        this.g = new AtomicReferenceArray(v9a.f);
    }

    @Override // r4a
    public final int g() {
        return v9a.f;
    }

    @Override // r4a
    public final void h(int i, jz2 jz2Var) {
        this.g.set(i, v9a.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
