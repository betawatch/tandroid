// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
    public final void h(int i, jz2 jz2Var) {
        this.g.set(i, w9a.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
