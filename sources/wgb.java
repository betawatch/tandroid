// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
