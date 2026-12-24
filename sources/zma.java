// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zma extends rha {
    public final /* synthetic */ AtomicReferenceArray g;

    public zma(long j, zma zmaVar, int i) {
        super(j, zmaVar, i);
        this.g = new AtomicReferenceArray(yma.f);
    }

    @Override // rha
    public final int g() {
        return yma.f;
    }

    @Override // rha
    public final void h(int i, k23 k23Var) {
        this.g.set(i, yma.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
