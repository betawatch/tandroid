// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
