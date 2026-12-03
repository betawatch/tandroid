// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class vgb implements hn4 {
    public final /* synthetic */ nhb a;

    public vgb(nhb nhbVar) {
        this.a = nhbVar;
    }

    @Override // hn4
    public final void setInvert(float f) {
        nhb nhbVar = this.a;
        ol.k3(nhbVar.n, f > 0.5f);
        ol.n3(nhbVar.n, f > 0.5f);
    }

    @Override // hn4
    public final void invalidate() {
    }
}
