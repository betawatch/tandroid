// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class x6a extends s1a {
    public final /* synthetic */ AtomicReferenceArray g;

    public x6a(long j, x6a x6aVar, int i) {
        super(j, x6aVar, i);
        this.g = new AtomicReferenceArray(w6a.f);
    }

    @Override // s1a
    public final int g() {
        return w6a.f;
    }

    @Override // s1a
    public final void h(int i, vx2 vx2Var) {
        this.g.set(i, w6a.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
