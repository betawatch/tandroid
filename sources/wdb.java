// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class wdb implements wm4 {
    public final /* synthetic */ neb a;

    public wdb(neb nebVar) {
        this.a = nebVar;
    }

    @Override // wm4
    public final void setInvert(float f) {
        neb nebVar = this.a;
        pm.o3(nebVar.n, f > 0.5f);
        pm.r3(nebVar.n, f > 0.5f);
    }

    @Override // wm4
    public final void invalidate() {
    }
}
