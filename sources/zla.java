// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zla extends rga {
    public final /* synthetic */ AtomicReferenceArray g;

    public zla(long j, zla zlaVar, int i) {
        super(j, zlaVar, i);
        this.g = new AtomicReferenceArray(yla.f);
    }

    @Override // rga
    public final int g() {
        return yla.f;
    }

    @Override // rga
    public final void h(int i, i23 i23Var) {
        this.g.set(i, yla.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
