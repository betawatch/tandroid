// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class wgb implements jn4 {
    public final /* synthetic */ ohb a;

    public wgb(ohb ohbVar) {
        this.a = ohbVar;
    }

    @Override // jn4
    public final void setInvert(float f) {
        ohb ohbVar = this.a;
        pl.l3(ohbVar.n, f > 0.5f);
        pl.o3(ohbVar.n, f > 0.5f);
    }

    @Override // jn4
    public final void invalidate() {
    }
}
