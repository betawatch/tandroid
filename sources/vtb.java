// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class vtb implements et4 {
    public final /* synthetic */ nub a;

    public vtb(nub nubVar) {
        this.a = nubVar;
    }

    @Override // et4
    public final void setInvert(float f) {
        nub nubVar = this.a;
        an.o3(nubVar.n, f > 0.5f);
        an.r3(nubVar.n, f > 0.5f);
    }

    @Override // et4
    public final void invalidate() {
    }
}
